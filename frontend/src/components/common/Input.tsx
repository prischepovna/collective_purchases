import React from 'react';

interface InputProps {
    label?: string;
    type?: string;
    placeholder?: string;
    value: string;
    onChange: (value: string) => void;
    error?: string;
    required?: boolean;
    disabled?: boolean;
    className?: string;
}

export const Input: React.FC<InputProps> = ({
                                                label, type = 'text', placeholder, value, onChange, error, required = false, disabled = false, className = '',
                                            }) => {
    return (
        <div className={`mb-4 ${className}`}>
            {label && (
                <label className="block text-sm font-medium text-gray-DEFAULT mb-1">
                    {label}{required && <span className="text-error ml-1">*</span>}
                </label>
            )}
            <input type={type} value={value} onChange={(e) => onChange(e.target.value)} placeholder={placeholder}
                   disabled={disabled}
                   className={`w-full h-11 px-4 bg-gray-light border rounded-lg text-sm text-gray-dark placeholder-gray-DEFAULT focus:outline-none focus:ring-2 focus:ring-primary focus:border-transparent transition-all duration-200 ${
                       error ? 'border-error focus:ring-error' : 'border-gray-border'
                   } ${disabled ? 'opacity-50 cursor-not-allowed' : ''}`} />
            {error && <p className="mt-1 text-sm text-error">{error}</p>}
        </div>
    );
};