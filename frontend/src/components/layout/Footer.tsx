import React from 'react';

export const Footer: React.FC = () => {
    return (
        <footer className="bg-gray-dark text-gray-300 mt-auto">
            <div className="max-w-7xl mx-auto px-6 py-12">
                <div className="grid grid-cols-4 gap-8">
                    <div>
                        <h3 className="text-white font-semibold mb-4">О платформе</h3>
                        <p className="text-sm leading-relaxed">Платформа коллективных покупок позволяет объединяться для совместных закупок со скидками до 30%</p>
                    </div>
                    <div>
                        <h3 className="text-white font-semibold mb-4">Помощь</h3>
                        <ul className="space-y-2 text-sm">
                            <li><a href="#" className="hover:text-primary transition-colors">FAQ</a></li>
                            <li><a href="#" className="hover:text-primary transition-colors">Поддержка</a></li>
                            <li><a href="#" className="hover:text-primary transition-colors">Контакты</a></li>
                        </ul>
                    </div>
                    <div>
                        <h3 className="text-white font-semibold mb-4">Правовая информация</h3>
                        <ul className="space-y-2 text-sm">
                            <li><a href="#" className="hover:text-primary transition-colors">Оферта</a></li>
                            <li><a href="#" className="hover:text-primary transition-colors">Политика конфиденциальности</a></li>
                        </ul>
                    </div>
                    <div>
                        <h3 className="text-white font-semibold mb-4">Мы в соцсетях</h3>
                        <div className="flex space-x-4">
                            <a href="#" className="w-8 h-8 rounded-full bg-gray-700 flex items-center justify-center hover:bg-primary transition-colors text-xs">VK</a>
                            <a href="#" className="w-8 h-8 rounded-full bg-gray-700 flex items-center justify-center hover:bg-primary transition-colors text-xs">TG</a>
                            <a href="#" className="w-8 h-8 rounded-full bg-gray-700 flex items-center justify-center hover:bg-primary transition-colors text-xs">GH</a>
                        </div>
                    </div>
                </div>
                <div className="border-t border-gray-700 mt-8 pt-8 text-center text-sm">
                    <p>&copy; 2026 CollectivePurchases. Все права защищены.</p>
                </div>
            </div>
        </footer>
    );
};