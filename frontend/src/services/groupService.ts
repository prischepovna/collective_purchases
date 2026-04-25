import { api } from './api';
import type { Group, GroupCreateDTO } from '../types';

export const groupService = {
    async getAllGroups(): Promise<Group[]> {
        const response = await api.get<Group[]>('/groups');
        return response.data;
    },

    async getGroupById(id: number): Promise<Group> {
        const response = await api.get<Group>(`/groups/${id}`);
        return response.data;
    },

    async createGroup(data: GroupCreateDTO): Promise<Group> {
        const response = await api.post<Group>('/groups', data);
        return response.data;
    },

    async joinGroup(groupId: number): Promise<Group> {
        const response = await api.post<Group>(`/groups/${groupId}/join`);
        return response.data;
    },

    async closeGroup(groupId: number): Promise<Group> {
        const response = await api.post<Group>(`/groups/${groupId}/close`);
        return response.data;
    },

    async cancelGroup(groupId: number): Promise<Group> {
        const response = await api.post<Group>(`/groups/${groupId}/cancel`);
        return response.data;
    },

    async getGroupsByStatus(status: string): Promise<Group[]> {
        const response = await api.get<Group[]>(`/groups/status/${status}`);
        return response.data;
    },
};