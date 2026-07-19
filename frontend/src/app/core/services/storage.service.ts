import { Injectable } from '@angular/core';
import { AuthResponse } from '../models/auth-response';
import { STORAGE_KEYS } from '../constants/storage.constants';

@Injectable({
  providedIn: 'root'
})
export class StorageService {

  saveToken(token: string): void {

    localStorage.setItem(
      STORAGE_KEYS.TOKEN,
      token
    );

  }

  getToken(): string | null {

    return localStorage.getItem(
      STORAGE_KEYS.TOKEN
    );

  }

  saveUser(user: AuthResponse): void {

    localStorage.setItem(
      STORAGE_KEYS.USER,
      JSON.stringify(user)
    );

  }

  getUser(): AuthResponse | null {

    const user = localStorage.getItem(
      STORAGE_KEYS.USER
    );

    return user ? JSON.parse(user) : null;

  }

  removeToken(): void {

    localStorage.removeItem(
      STORAGE_KEYS.TOKEN
    );

  }

  removeUser(): void {

    localStorage.removeItem(
      STORAGE_KEYS.USER
    );

  }

  clear(): void {

    this.removeToken();

    this.removeUser();

  }

}