import { Injectable } from '@angular/core';

import { HttpClient } from '@angular/common/http';

import { Observable } from 'rxjs';

import { environment } from '../../../environments/environment';

import { ExpenseSummaryResponse } from '../models/ai/expense-summary-response';
import { ChatResponse } from '../models/ai/chat-response';

@Injectable({
  providedIn: 'root'
})
export class AIService {

  constructor(
    private http: HttpClient
  ) {}

  getExpenseSummary(): Observable<ExpenseSummaryResponse> {

    return this.http.get<ExpenseSummaryResponse>(
      `${environment.apiUrl}/ai/expense-summary`
    );

  }

    askQuestion(question: string) {

      return this.http.post<ChatResponse>(
          `${environment.apiUrl}/ai/expense-faq`,
          {
              question
          }
      );

  }

}