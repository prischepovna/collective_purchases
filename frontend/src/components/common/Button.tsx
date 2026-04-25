import React from 'react';

interface ButtonProps {
    children: React.ReactNode;
    variant?: 'primary' | 'secondary' | 'outline';
    size?: 'sm' | 'md' | 'lg';
    onClick?: () => void;
    type?: 'button' | 'submit' | 'reset';
    className?: string;
    disabled?: boolean;
}

export const Button: React.FC<ButtonProps> = ({
                                                  children, variant = 'primary', size = 'md', onClick, type = 'button', className = '', disabled = false,
                                              }) => {
    const baseStyles = 'font-medium rounded-lg transition-colors duration-200 focus:outline-none focus:ring-2 focus:ring-offset-2';
    const variantStyles = {
        primary: 'bg-primary text-white hover:bg-primary-hover focus:ring-primary',
        secondary: 'bg-gray-dark text-white hover:bg-gray-700 focus:ring-gray-dark',
        outline: 'bg-transparent border-2 border-gray-border text-gray-dark hover:bg-gray-light focus:ring-gray-border',
    };
    const sizeStyles = { sm: 'px-3 py-2 text-sm', md: 'px-4 py-2.5 text-sm', lg: 'px-6 py-3 text-base' };
    const disabledStyles = disabled ? 'opacity-50 cursor-not-allowed' : 'cursor-pointer';

    return (
        <button type={type} onClick={onClick} disabled={disabled}
                className={`${baseStyles} ${variantStyles[variant]} ${sizeStyles[size]} ${disabledStyles} ${className}`}>
            {children}
        </button>
    );
};