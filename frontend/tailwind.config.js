/** @type {import('tailwindcss').Config} */
export default {
    content: [
        "./index.html",
        "./src/**/*.{js,ts,jsx,tsx}",
    ],
    theme: {
        extend: {
            colors: {
                primary: {
                    DEFAULT: '#2196F3',
                    hover: '#1976D2',
                },
                success: '#4CAF50',
                warning: '#FF9800',
                error: '#F44336',
                gray: {
                    light: '#F5F5F5',
                    DEFAULT: '#757575',
                    dark: '#333333',
                    border: '#E0E0E0',
                }
            },
            fontFamily: {
                sans: ['Inter', 'system-ui', 'sans-serif'],
            },
            boxShadow: {
                card: '0 2px 8px rgba(0,0,0,0.08)',
                header: '0 2px 4px rgba(0,0,0,0.1)',
            }
        },
    },
    plugins: [],
}