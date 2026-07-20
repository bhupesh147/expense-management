import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';

import { environment } from '../../../environments/environment';
import { ApiResponse } from '../models/api-response';

import {
  Category,
  CategoryStats,
  CreateCategoryRequest,
  UpdateCategoryRequest
} from '../models/category';

@Injectable({
  providedIn: 'root'
})
export class CategoryService {

  private http = inject(HttpClient);

  private API = `${environment.apiUrl}/categories`;

  getAll() {

    return this.http.get<ApiResponse<Category[]>>(this.API);

  }

  getStats() {

    return this.http.get<ApiResponse<CategoryStats>>(
      `${this.API}/stats`
    );

  }

  create(request: CreateCategoryRequest) {

    return this.http.post<ApiResponse<Category>>(
      this.API,
      request
    );

  }

  update(
    id: number,
    request: UpdateCategoryRequest
  ) {

    return this.http.put<ApiResponse<Category>>(
      `${this.API}/${id}`,
      request
    );

  }

  delete(id: number) {

    return this.http.delete<ApiResponse<void>>(
      `${this.API}/${id}`
    );

  }

}