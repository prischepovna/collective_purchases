import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom';
import { Layout } from './components/layout/Layout';
import { LoginPage } from './pages/auth/LoginPage';
import { RegisterPage } from './pages/auth/RegisterPage';

const CatalogPage = () => <div className="p-6"><h1 className="text-2xl font-bold">Каталог</h1></div>;
const ProfilePage = () => <div className="p-6"><h1 className="text-2xl font-bold">Личный кабинет</h1></div>;
const SellerDashboard = () => <div className="p-6"><h1 className="text-2xl font-bold">Панель продавца</h1></div>;
const AdminDashboard = () => <div className="p-6"><h1 className="text-2xl font-bold">Админ-панель</h1></div>;

const ProtectedRoute = ({ children, allowedRoles }: { children: React.ReactNode; allowedRoles?: string[] }) => {
    const token = localStorage.getItem('accessToken');
    if (!token) return <Navigate to="/auth/login" replace />;
    // Проверка ролей (упрощённо)
    if (allowedRoles?.length) {
        try {
            const payload = JSON.parse(atob(token.split('.')[1]));
            if (!allowedRoles.includes(payload.role)) return <Navigate to="/" replace />;
        } catch { return <Navigate to="/auth/login" replace />; }
    }
    return <>{children}</>;
};

function App() {
    return (
        <Router>
            <Routes>
                <Route path="/auth/login" element={<LoginPage />} />
                <Route path="/auth/register" element={<RegisterPage />} />
                <Route path="/" element={<ProtectedRoute><Layout><CatalogPage /></Layout></ProtectedRoute>} />
                <Route path="/profile/*" element={<ProtectedRoute><Layout><ProfilePage /></Layout></ProtectedRoute>} />
                <Route path="/seller" element={<ProtectedRoute allowedRoles={['SELLER', 'ADMIN']}><Layout><SellerDashboard /></Layout></ProtectedRoute>} />
                <Route path="/admin" element={<ProtectedRoute allowedRoles={['ADMIN']}><Layout><AdminDashboard /></Layout></ProtectedRoute>} />
                <Route path="*" element={<Navigate to="/" replace />} />
            </Routes>
        </Router>
    );
}

export default App;