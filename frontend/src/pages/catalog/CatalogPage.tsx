import { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import { groupService } from '../../services/groupService';
import type { Group } from '../../types';

export const CatalogPage: React.FC = () => {
    const [groups, setGroups] = useState<Group[]>([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState<string | null>(null);

    useEffect(() => {
        loadGroups();
    }, []);

    const loadGroups = async () => {
        try {
            setLoading(true);
            const data = await groupService.getAllGroups();
            setGroups(data);
            setError(null);
        } catch (err) {
            setError('Не удалось загрузить группы');
            console.error('Error loading groups:', err);
        } finally {
            setLoading(false);
        }
    };

    if (loading) {
        return (
            <div className="max-w-7xl mx-auto px-6 py-12">
                <div className="text-center text-gray-DEFAULT">Загрузка...</div>
            </div>
        );
    }

    if (error) {
        return (
            <div className="max-w-7xl mx-auto px-6 py-12">
                <div className="text-center text-error">{error}</div>
            </div>
        );
    }

    return (
        <div className="max-w-7xl mx-auto px-6 py-12">
            <h1 className="text-3xl font-bold text-gray-dark mb-8">
                Каталог групповых заказов
            </h1>

            {groups.length === 0 ? (
                <div className="text-center py-12">
                    <p className="text-gray-DEFAULT text-lg mb-4">
                        Пока нет активных групповых заказов
                    </p>
                    <Link
                        to="/groups/create"
                        className="inline-block bg-primary text-white px-6 py-3 rounded-lg font-medium hover:bg-primary-hover transition-colors"
                    >
                        Создать первую группу
                    </Link>
                </div>
            ) : (
                <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
                    {groups.map((group) => (
                        <div
                            key={group.id}
                            className="bg-white rounded-xl shadow-card border border-gray-border overflow-hidden hover:shadow-lg transition-shadow"
                        >
                            {/* Изображение */}
                            <div className="h-44 bg-gray-light flex items-center justify-center">
                                <span className="text-gray-DEFAULT text-sm">Нет фото</span>
                            </div>

                            {/* Контент карточки */}
                            <div className="p-4">
                                <h3 className="font-semibold text-gray-dark mb-2 line-clamp-2">
                                    {group.title}
                                </h3>
                                <p className="text-sm text-gray-DEFAULT mb-4 line-clamp-2">
                                    {group.description || 'Описание отсутствует'}
                                </p>

                                {/* Прогресс */}
                                <div className="mb-3">
                                    <div className="h-2 bg-gray-border rounded-full overflow-hidden">
                                        <div
                                            className="h-full bg-primary transition-all"
                                            style={{
                                                width: `${Math.min(
                                                    (group.currentParticipants / group.minParticipants) * 100,
                                                    100
                                                )}%`,
                                            }}
                                        />
                                    </div>
                                    <p className="text-xs text-gray-DEFAULT mt-1">
                                        {group.currentParticipants} из {group.minParticipants} участников
                                    </p>
                                </div>

                                {/* Таймер */}
                                <div className="flex items-center text-warning text-sm mb-4">
                                    <svg className="w-4 h-4 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                        <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z" />
                                    </svg>
                                    {new Date(group.deadline).toLocaleDateString('ru-RU')}
                                </div>

                                {/* Кнопка */}
                                <Link
                                    to={`/groups/${group.id}`}
                                    className="block w-full bg-primary text-white text-center py-2.5 rounded-lg font-medium hover:bg-primary-hover transition-colors"
                                >
                                    Подробнее
                                </Link>
                            </div>
                        </div>
                    ))}
                </div>
            )}
        </div>
    );
};