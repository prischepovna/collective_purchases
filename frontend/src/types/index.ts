// Пользователь
export interface User {
    id: number;
    username: string;
    email: string;
    firstName?: string;
    lastName?: string;
    phone?: string;
    role: 'USER' | 'SELLER' | 'ADMIN';
    isActive: boolean;
    createdAt: string;
}

// DTO для аутентификации
export interface RegisterDTO {
    username: string;
    email: string;
    password: string;
    firstName?: string;
    lastName?: string;
    phone?: string;
    role?: 'USER' | 'SELLER' | 'ADMIN';
}

export interface LoginDTO {
    usernameOrEmail: string;
    password: string;
}

export interface JwtTokenDTO {
    accessToken: string;
    refreshToken: string;
    tokenType: string;
    expiresIn: number;
}

// Группа
export interface Group {
    id: number;
    title: string;
    description?: string;
    minParticipants: number;
    maxParticipants?: number;
    currentParticipants: number;
    status: 'DRAFT' | 'ACTIVE' | 'CLOSED' | 'COMPLETED' | 'CANCELLED';
    deadline: string;
    discountPercent?: number;
    initiator: User;
    createdAt: string;
    closedAt?: string;
}

export interface GroupCreateDTO {
    title: string;
    description?: string;
    minParticipants: number;
    maxParticipants?: number;
    deadline: string;
    productIds?: number[];
}

// Товар
export interface Product {
    id: number;
    name: string;
    description?: string;
    basePrice: number;
    seller: User;
    stockQuantity: number;
    imageUrl?: string;
    isActive: boolean;
    createdAt: string;
}

export interface ProductDTO {
    name: string;
    description?: string;
    basePrice: number;
    categoryId?: number;
    stockQuantity?: number;
    imageUrl?: string;
}