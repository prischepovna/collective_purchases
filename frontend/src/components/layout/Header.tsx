import React from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { useAuthStore } from '../../store/authStore';

export const Header: React.FC = () => {
    const { isAuthenticated, logout, getUserRole } = useAuthStore();
    const navigate = useNavigate();
    const role = getUserRole();

    const handleLogout = () => {
        logout();
        navigate('/auth/login');
    };

    return (
        <header className="bg-white shadow-header sticky top-0 z-50">
            <div className="max-w-7xl mx-auto px-6">
                <div className="flex items-center justify-between h-20">
                    <Link to="/" className="flex items-center">
                        <span className="text-2xl font-bold text-primary">CollectivePurchases</span>
                    </Link>

                    <div className="flex-1 max-w-xl mx-8">
                        <div className="relative">
                            <input type="text" placeholder="Поиск товаров и групп..."
                                   className="w-full h-10 pl-10 pr-4 bg-gray-light rounded-lg text-sm focus:outline-none focus:ring-2 focus:ring-primary" />
                            <svg className="absolute left-3 top-1/2 transform -translate-y-1/2 w-5 h-5 text-gray-DEFAULT" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z" />
                            </svg>
                        </div>
                    </div>

                    <div className="flex items-center space-x-4">
                        {isAuthenticated ? (
                            <>
                                {role === 'SELLER' && (
                                    <Link to="/seller" className="text-gray-DEFAULT hover:text-primary transition-colors text-sm">
                                        Панель продавца
                                    </Link>
                                )}
                                {role === 'ADMIN' && (
                                    <Link to="/admin" className="text-gray-DEFAULT hover:text-primary transition-colors text-sm">
                                        Админ-панель
                                    </Link>
                                )}
                                <Link to="/groups/create" className="bg-primary text-white px-6 py-2.5 rounded-lg text-sm font-medium hover:bg-primary-hover transition-colors">
                                    Создать группу
                                </Link>
                                <button onClick={handleLogout} className="w-10 h-10 rounded-full bg-gray-border flex items-center justify-center hover:bg-gray-200 transition-colors">
                                    <svg className="w-5 h-5 text-gray-DEFAULT" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                        <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M17 16l4-4m0 0l-4-4m4 4H7m6 4v1a3 3 0 01-3 3H6a3 3 0 01-3-3V7a3 3 0 013-3h4a3 3 0 013 3v1" />
                                    </svg>
                                </button>
                            </>
                        ) : (
                            <>
                                <Link to="/auth/register" className="bg-primary text-white px-6 py-2.5 rounded-lg text-sm font-medium hover:bg-primary-hover transition-colors">
                                    Регистрация
                                </Link>
                                <Link to="/auth/login" className="w-10 h-10 rounded-full bg-gray-border flex items-center justify-center hover:bg-gray-200 transition-colors">
                                    <svg className="w-5 h-5 text-gray-DEFAULT" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                        <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M16 7a4 4 0 11-8 0 4 4 0 018 0zM12 14a7 7 0 00-7 7h14a7 7 0 00-7-7z" />
                                    </svg>
                                </Link>
                            </>
                        )}
                    </div>
                </div>
            </div>

            <nav className="border-t border-gray-border">
                <div className="max-w-7xl mx-auto px-6">
                    <div className="flex items-center space-x-8 h-12">
                        <Link to="/" className="text-primary font-medium border-b-2 border-primary">Каталог</Link>
                        <Link to="/profile/groups/active" className="text-gray-DEFAULT hover:text-primary transition-colors">Мои группы</Link>
                        <Link to="/profile/history" className="text-gray-DEFAULT hover:text-primary transition-colors">История</Link>
                        {role === 'SELLER' && <Link to="/seller" className="text-gray-DEFAULT hover:text-primary transition-colors">Продавцам</Link>}
                    </div>
                </div>
            </nav>
        </header>
    );
};