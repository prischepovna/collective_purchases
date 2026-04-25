import { api } from './api';
import type { User, RegisterDTO, LoginDTO, JwtTokenDTO } from '../types';

export const authService = {
    async register(data: RegisterDTO): Promise<User> {
        const response = await api.post<User>('/auth/register', data);
        return response.data;
    },

    async login(credentials: LoginDTO): Promise<JwtTokenDTO> {
        const response = await api.post<JwtTokenDTO>('/auth/login', credentials);
        if (response.data.accessToken) {
            localStorage.setItem('accessToken', response.data.accessToken);
            localStorage.setItem('refreshToken', response.data.refreshToken);
        }
        return response.data;
    },

    async refreshToken(refreshToken: string): Promise<JwtTokenDTO> {
        const response = await api.post<JwtTokenDTO>('/auth/refresh', null, {
            params: { refreshToken },
        });
        if (response.data.accessToken) {
            localStorage.setItem('accessToken', response.data.accessToken);
        }
        return response.data;
    },

    logout() {
        localStorage.removeItem('accessToken');
        localStorage.removeItem('refreshToken');
    },

    getCurrentUser(): User | null {
        const token = localStorage.getItem('accessToken');
        if (!token) return null;
        try {
            const payload = JSON.parse(atob(token.split('.')[1]));
            return {
                id: payload.userId,
                username: payload.username,
                role: payload.role,
            } as User;
        } catch {
            return null;
        }
    },

    isAuthenticated(): boolean {
        return !!localStorage.getItem('accessToken');
    },
};