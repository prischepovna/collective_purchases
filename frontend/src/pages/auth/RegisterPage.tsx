import { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { Input } from '../../components/common/Input';
import { Button } from '../../components/common/Button';
import { useAuthStore } from '../../store/authStore';

export const RegisterPage: React.FC = () => {
    const [formData, setFormData] = useState({
        username: '', email: '', password: '', confirmPassword: '', firstName: '', lastName: '', phone: '',
        role: 'USER' as 'USER' | 'SELLER' | 'ADMIN',
    });
    const [errors, setErrors] = useState<{ [key: string]: string }>({});
    const { register, isLoading, error } = useAuthStore();
    const navigate = useNavigate();

    const handleChange = (field: string, value: string) => {
        setFormData(prev => ({ ...prev, [field]: value }));
        if (errors[field]) setErrors(prev => ({ ...prev, [field]: '' }));
    };

    const validate = () => {
        const newErrors: { [key: string]: string } = {};
        if (!formData.username.trim()) newErrors.username = 'Введите имя пользователя';
        else if (formData.username.length < 3) newErrors.username = 'Имя должно содержать не менее 3 символов';
        if (!formData.email.trim()) newErrors.email = 'Введите email';
        else if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(formData.email)) newErrors.email = 'Введите корректный email';
        if (!formData.password) newErrors.password = 'Введите пароль';
        else if (formData.password.length < 6) newErrors.password = 'Пароль должен содержать не менее 6 символов';
        if (formData.password !== formData.confirmPassword) newErrors.confirmPassword = 'Пароли не совпадают';
        if (!formData.firstName.trim()) newErrors.firstName = 'Введите имя';
        if (!formData.lastName.trim()) newErrors.lastName = 'Введите фамилию';
        setErrors(newErrors);
        return Object.keys(newErrors).length === 0;
    };

    const handleSubmit = async (e: React.FormEvent) => {
        e.preventDefault();
        if (!validate()) return;
        try {
            await register({ ...formData });
            navigate('/auth/login');
        } catch (err) { console.error('Register error:', err); }
    };

    return (
        <div className="min-h-screen bg-gray-light flex items-center justify-center py-12 px-4">
            <div className="max-w-2xl w-full">
                <div className="text-center mb-8">
                    <h1 className="text-3xl font-bold text-primary mb-2">CollectivePurchases</h1>
                    <p className="text-gray-DEFAULT">Создайте аккаунт</p>
                </div>
                <div className="bg-white rounded-xl shadow-card p-8">
                    {error && <div className="mb-4 p-3 bg-red-50 border border-error rounded-lg text-error text-sm">{error}</div>}
                    <form onSubmit={handleSubmit}>
                        <div className="grid grid-cols-2 gap-4">
                            <Input label="Имя пользователя *" type="text" placeholder="username" value={formData.username} onChange={(v) => handleChange('username', v)} error={errors.username} required />
                            <Input label="Email *" type="email" placeholder="email@example.com" value={formData.email} onChange={(v) => handleChange('email', v)} error={errors.email} required />
                        </div>
                        <div className="grid grid-cols-2 gap-4">
                            <Input label="Имя *" type="text" placeholder="Иван" value={formData.firstName} onChange={(v) => handleChange('firstName', v)} error={errors.firstName} required />
                            <Input label="Фамилия *" type="text" placeholder="Иванов" value={formData.lastName} onChange={(v) => handleChange('lastName', v)} error={errors.lastName} required />
                        </div>
                        <Input label="Телефон" type="tel" placeholder="+375 (XX) XXX-XX-XX" value={formData.phone} onChange={(v) => handleChange('phone', v)} error={errors.phone} />
                        <div className="grid grid-cols-2 gap-4">
                            <Input label="Пароль *" type="password" placeholder="••••••••" value={formData.password} onChange={(v) => handleChange('password', v)} error={errors.password} required />
                            <Input label="Подтвердите пароль *" type="password" placeholder="••••••••" value={formData.confirmPassword} onChange={(v) => handleChange('confirmPassword', v)} error={errors.confirmPassword} required />
                        </div>
                        <div className="mb-6">
                            <label className="block text-sm font-medium text-gray-DEFAULT mb-3">Тип аккаунта</label>
                            <div className="grid grid-cols-3 gap-4">
                                {(['USER', 'SELLER', 'ADMIN'] as const).map((r) => (
                                    <label key={r} className={`flex items-center justify-center p-4 border-2 rounded-lg cursor-pointer transition-all ${formData.role === r ? 'border-primary bg-blue-50' : 'border-gray-border hover:border-gray-300'}`}>
                                        <input type="radio" name="role" value={r} checked={formData.role === r} onChange={(e) => handleChange('role', e.target.value)} className="sr-only" />
                                        <div className="text-center"><div className="text-2xl mb-1">{r === 'USER' ? '🛒' : r === 'SELLER' ? '🏪' : '👑'}</div><div className="text-sm font-medium">{r === 'USER' ? 'Покупатель' : r === 'SELLER' ? 'Продавец' : 'Админ'}</div></div>
                                    </label>
                                ))}
                            </div>
                            <p className="mt-2 text-xs text-gray-DEFAULT italic">* В реальном проекте роль "Админ" назначается вручную</p>
                        </div>
                        <Button type="submit" variant="primary" size="lg" className="w-full" disabled={isLoading}>{isLoading ? 'Регистрация...' : 'Зарегистрироваться'}</Button>
                    </form>
                    <div className="relative my-6">
                        <div className="absolute inset-0 flex items-center"><div className="w-full border-t border-gray-border"></div></div>
                        <div className="relative flex justify-center text-sm"><span className="px-2 bg-white text-gray-DEFAULT">или</span></div>
                    </div>
                    <div className="space-y-3">
                        <Button variant="outline" className="w-full"><span className="flex items-center justify-center"><svg className="w-5 h-5 mr-2" viewBox="0 0 24 24"><path fill="#4285F4" d="M22.56 12.25c0-.78-.07-1.53-.2-2.25H12v4.26h5.92c-.26 1.37-1.04 2.53-2.21 3.31v2.77h3.57c2.08-1.92 3.28-4.74 3.28-8.09z"/><path fill="#34A853" d="M12 23c2.97 0 5.46-.98 7.28-2.66l-3.57-2.77c-.98.66-2.23 1.06-3.71 1.06-2.86 0-5.29-1.93-6.16-4.53H2.18v2.84C3.99 20.53 7.7 23 12 23z"/><path fill="#FBBC05" d="M5.84 14.09c-.22-.66-.35-1.36-.35-2.09s.13-1.43.35-2.09V7.07H2.18C1.43 8.55 1 10.22 1 12s.43 3.45 1.18 4.93l2.85-2.22.81-.62z"/><path fill="#EA4335" d="M12 5.38c1.62 0 3.06.56 4.21 1.64l3.15-3.15C17.45 2.09 14.97 1 12 1 7.7 1 3.99 3.47 2.18 7.07l3.66 2.84c.87-2.6 3.3-4.53 6.16-4.53z"/></svg>Войти через Google</span></Button>
                        <Button variant="outline" className="w-full"><span className="flex items-center justify-center"><svg className="w-5 h-5 mr-2" fill="#181717" viewBox="0 0 24 24"><path d="M12 0c-6.626 0-12 5.373-12 12 0 5.302 3.438 9.8 8.207 11.387.599.111.793-.261.793-.577v-2.234c-3.338.726-4.033-1.416-4.033-1.416-.546-1.387-1.333-1.756-1.333-1.756-1.089-.745.083-.729.083-.729 1.205.084 1.839 1.237 1.839 1.237 1.07 1.834 2.807 1.304 3.492.997.107-.775.418-1.305.762-1.604-2.665-.305-5.467-1.334-5.467-5.931 0-1.311.469-2.381 1.236-3.221-.124-.303-.535-1.524.117-3.176 0 0 1.008-.322 3.301 1.23.957-.266 1.983-.399 3.003-.404 1.02.005 2.047.138 3.006.404 2.291-1.552 3.297-1.23 3.297-1.23.653 1.653.242 2.874.118 3.176.77.84 1.235 1.911 1.235 3.221 0 4.609-2.807 5.624-5.479 5.921.43.372.823 1.102.823 2.222v3.293c0 .319.192.694.801.576 4.765-1.589 8.199-6.086 8.199-11.386 0-6.627-5.373-12-12-12z"/></svg>Войти через GitHub</span></Button>
                    </div>
                    <p className="mt-6 text-center text-sm text-gray-DEFAULT">Уже есть аккаунт? <Link to="/auth/login" className="text-primary font-medium hover:underline">Войти</Link></p>
                </div>
            </div>
        </div>
    );
};