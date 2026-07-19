import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { environment } from '../../../environments/environment';
import { ApiResponse } from '../models/api-response';
import { Expense } from '../models/expense';

@Injectable({
  providedIn: 'root'
})
export class ExpenseApprovalService {

  private http = inject(HttpClient);

  private API = `${environment.apiUrl}/admin/expenses`;

  getPendingExpenses(): Observable<ApiResponse<Expense[]>> {

    return this.http.get<ApiResponse<Expense[]>>(
      `${this.API}/pending`
    );

  }

  getAllExpenses(): Observable<ApiResponse<Expense[]>> {

    return this.http.get<ApiResponse<Expense[]>>(
      this.API
    );

  }

  approveExpense(id: number): Observable<ApiResponse<Expense>> {

    return this.http.put<ApiResponse<Expense>>(
      `${this.API}/${id}/approve`,
      {}
    );

  }

  rejectExpense(
    id: number,
    rejectionReason: string
  ): Observable<ApiResponse<Expense>> {

    return this.http.put<ApiResponse<Expense>>(
      `${this.API}/${id}/reject`,
      {
        rejectionReason
      }
    );

  }

}