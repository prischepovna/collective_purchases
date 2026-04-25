import axios, { AxiosError } from 'axios';
import type { AxiosInstance, AxiosRequestConfig } from 'axios';

const API_BASE_URL = 'http://localhost:8080/api/v1';

class ApiService {
    private readonly api: AxiosInstance;

    constructor() {
        this.api = axios.create({
            baseURL: API_BASE_URL,
            headers: { 'Content-Type': 'application/json' },
        });

        this.api.interceptors.request.use((config) => {
            const token = localStorage.getItem('accessToken');
            if (token) {
                config.headers.Authorization = `Bearer ${token}`;
            }
            return config;
        }, (error) => Promise.reject(error));

        this.api.interceptors.response.use(
            (response) => response,
            async (error: AxiosError) => {
                const originalRequest = error.config as AxiosRequestConfig & { _retry?: boolean };

                if (error.response?.status === 401 && !originalRequest._retry) {
                    originalRequest._retry = true;
                    try {
                        const refreshToken = localStorage.getItem('refreshToken');
                        if (refreshToken) {
                            const response = await axios.post(`${API_BASE_URL}/auth/refresh`, null, {
                                params: { refreshToken },
                            });
                            const { accessToken } = response.data;
                            localStorage.setItem('accessToken', accessToken);
                            originalRequest.headers = originalRequest.headers || {};
                            originalRequest.headers.Authorization = `Bearer ${accessToken}`;
                            return this.api(originalRequest);
                        }
                    } catch {
                        localStorage.removeItem('accessToken');
                        localStorage.removeItem('refreshToken');
                        window.location.href = '/auth/login';
                        return Promise.reject(error);
                    }
                }
                return Promise.reject(error);
            }
        );
    }

    get<T>(url: string, config?: AxiosRequestConfig) {
        return this.api.get<T>(url, config);
    }

    post<T>(url: string, data?: unknown, config?: AxiosRequestConfig) {
        return this.api.post<T>(url, data, config);
    }

    put<T>(url: string, data?: unknown, config?: AxiosRequestConfig) {
        return this.api.put<T>(url, data, config);
    }

    delete<T>(url: string, config?: AxiosRequestConfig) {
        return this.api.delete<T>(url, config);
    }
}

export const api = new ApiService();