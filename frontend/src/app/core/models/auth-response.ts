export interface AuthResponse {

  token: string;

  id: number;

  username: string;

  email: string;

  fullName: string;

  roles: string[];

}