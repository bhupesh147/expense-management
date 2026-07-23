export interface ChatMessage {

  role: 'user' | 'assistant';

  message: string;

  timestamp: Date;

}