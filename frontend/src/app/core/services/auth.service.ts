import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';

import { Observable, tap } from 'rxjs';

import { environment } from '../../../environments/environment';

import { LoginRequest } from '../models/login-request';
import { RegisterRequest } from '../models/register-request';

import { ApiResponse } from '../models/api-response';
import { AuthResponse } from '../models/auth-response';

import { StorageService } from './storage.service';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  private readonly http = inject(HttpClient);

  private readonly storage = inject(StorageService);

  private readonly AUTH_API =
    `${environment.apiUrl}/auth`;

  login(request: LoginRequest): Observable<ApiResponse<AuthResponse>> {

    return this.http
      .post<ApiResponse<AuthResponse>>(
        `${this.AUTH_API}/login`,
        request
      )
      .pipe(
        tap(response => {

          this.storage.saveToken(response.data.token);

          this.storage.saveUser(response.data);

        })
      );

  }

  register(request: RegisterRequest): Observable<ApiResponse<AuthResponse>> {

    return this.http.post<ApiResponse<AuthResponse>>(
      `${this.AUTH_API}/register`,
      request
    );

  }

  logout(): void {

    this.storage.clear();

  }

  isLoggedIn(): boolean {

    return !!this.storage.getToken();

  }

  getToken(): string | null {

    return this.storage.getToken();

  }

  getCurrentUser(): AuthResponse | null {

    return this.storage.getUser();

  }

  getRoles(): string[] {

    return this.getCurrentUser()?.roles ?? [];

  }

  hasRole(role: string): boolean {

    return this.getRoles().includes(role);

  }

  hasAnyRole(...roles: string[]): boolean {

    return roles.some(role => this.hasRole(role));

  }

}