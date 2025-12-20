import apiClient from './apiClient';
import { API_ENDPOINTS } from '../config/api';
import type { ChatMessage, ChatRequest, ChatResponse } from '../types';

export const chatService = {
  sendMessage: async (prompt: string): Promise<ChatResponse> => {
    const request: ChatRequest = { prompt };
    const response = await apiClient.post<ChatResponse>(API_ENDPOINTS.CHAT.SEND, request);
    return response.data;
  },

  getHistory: async (): Promise<ChatMessage[]> => {
    const response = await apiClient.get<ChatMessage[]>(API_ENDPOINTS.CHAT.HISTORY);
    return response.data;
  },
};
