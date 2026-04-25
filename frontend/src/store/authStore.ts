import { create } from 'zustand';
import type { User, RegisterDTO, LoginDTO } from '../types';
import { authService } from '../services/authService';

interface AuthState {
    user: User | null;
    isAuthenticated: boolean;
    isLoading: boolean;
    error: string | null;
    login: (credentials: LoginDTO) => Promise<void>;
    register: (data: RegisterDTO) => Promise<void>;  // ← Здесь было RegisterDTO вместо data: RegisterDTO
    logout: () => void;
    clearError: () => void;
    getUserRole: () => string | null;
}

export const useAuthStore = create<AuthState>((set, get) => ({
    user: authService.getCurrentUser(),
    isAuthenticated: authService.isAuthenticated(),
    isLoading: false,
    error: null,

    login: async (credentials: LoginDTO) => {
        set({ isLoading: true, error: null });
        try {
            await authService.login(credentials);
            const user = authService.getCurrentUser();
            set({ user, isAuthenticated: true, isLoading: false });
        } catch (error: unknown) {
            const errorMessage =
                error && typeof error === 'object' && 'response' in error
                    ? (error as { response?: { data?: { message?: string } } }).response?.data?.message
                    : 'Ошибка входа';
            set({ error: errorMessage, isLoading: false });
            throw error;
        }
    },

    register: async (data: RegisterDTO) => {  // ← Здесь было RegisterDTO вместо data: RegisterDTO
        set({ isLoading: true, error: null });
        try {
            await authService.register(data);
            set({ isLoading: false });
        } catch (error: unknown) {
            const errorMessage =
                error && typeof error === 'object' && 'response' in error
                    ? (error as { response?: { data?: { message?: string } } }).response?.data?.message
                    : 'Ошибка регистрации';
            set({ error: errorMessage, isLoading: false });
            throw error;
        }
    },

    logout: () => {
        authService.logout();
        set({ user: null, isAuthenticated: false });
    },

    clearError: () => set({ error: null }),

    getUserRole: () => get().user?.role || null,
}));