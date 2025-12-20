// User types
export interface User {
  id: string;
  email: string;
}

// Auth types
export interface LoginRequest {
  email: string;
  password: string;
}

export interface RegisterRequest {
  email: string;
  password: string;
}

export interface AuthResponse {
  accessToken: string;
  refreshToken: string;
  user?: User;
}

export interface RefreshRequest {
  refreshToken: string;
}

// Chat types
export interface ChatMessage {
  id: string;
  prompt: string;
  response: string;
  timestamp: string;
}

export interface ChatRequest {
  prompt: string;
}

export interface ChatResponse {
  response: string;
  message?: ChatMessage;
}

// API Error
export interface ApiError {
  message: string;
  status?: number;
}
