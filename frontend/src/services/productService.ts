import { api } from './api';
import type { Product, ProductDTO } from '../types';

export const productService = {
    async getAllProducts(): Promise<Product[]> {
        const response = await api.get<Product[]>('/products');
        return response.data;
    },

    async getProductById(id: number): Promise<Product> {
        const response = await api.get<Product>(`/products/${id}`);
        return response.data;
    },

    async createProduct(data: ProductDTO): Promise<Product> {
        const response = await api.post<Product>('/products', data);
        return response.data;
    },

    async updateProduct(id: number, data: ProductDTO): Promise<Product> {
        const response = await api.put<Product>(`/products/${id}`, data);
        return response.data;
    },

    async deleteProduct(id: number): Promise<void> {
        await api.delete(`/products/${id}`);
    },
};