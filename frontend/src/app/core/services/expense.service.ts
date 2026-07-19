import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';

import { Observable } from 'rxjs';

import { environment } from '../../../environments/environment';

import { ApiResponse } from '../models/api-response';
import { Expense } from '../models/expense';

@Injectable({
  providedIn: 'root'
})
export class ExpenseService {

  private http = inject(HttpClient);

  private API =
    `${environment.apiUrl}/expenses`;

  getAll(): Observable<ApiResponse<Expense[]>> {

    return this.http.get<ApiResponse<Expense[]>>(this.API);

  }

  getById(id: number) {

    return this.http.get<ApiResponse<Expense>>(
      `${this.API}/${id}`
    );

  }

  create(expense: Expense) {

    return this.http.post<ApiResponse<Expense>>(
      this.API,
      expense
    );

  }

  update(id: number, expense: Expense) {

    return this.http.put<ApiResponse<Expense>>(
      `${this.API}/${id}`,
      expense
    );

  }

  delete(id: number) {

    return this.http.delete<ApiResponse<void>>(
      `${this.API}/${id}`
    );

  }

}