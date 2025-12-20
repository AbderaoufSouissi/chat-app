import apiClient from './apiClient';
import { tokenService } from './tokenService';
import { API_ENDPOINTS } from '../config/api';
import type { LoginRequest, RegisterRequest, AuthResponse } from '../types';

export const authService = {
  register: async (data: RegisterRequest): Promise<AuthResponse> => {
    const response = await apiClient.post<AuthResponse>(API_ENDPOINTS.AUTH.REGISTER, data);
    const { accessToken, refreshToken } = response.data;
    tokenService.setTokens(accessToken, refreshToken);
    return response.data;
  },

  login: async (data: LoginRequest): Promise<AuthResponse> => {
    const response = await apiClient.post<AuthResponse>(API_ENDPOINTS.AUTH.LOGIN, data);
    const { accessToken, refreshToken } = response.data;
    tokenService.setTokens(accessToken, refreshToken);
    return response.data;
  },

  logout: (): void => {
    tokenService.clearTokens();
  },

  isAuthenticated: (): boolean => {
    return tokenService.isAuthenticated();
  },
};
