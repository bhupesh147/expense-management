import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { environment } from '../../../environments/environment';
import { ApiResponse } from '../models/api-response';
import { Category } from '../models/category';

@Injectable({
  providedIn: 'root'
})
export class CategoryService {

    private http = inject(HttpClient);

    private API =
        `${environment.apiUrl}/categories`;

    getAll() {

        return this.http.get<ApiResponse<Category[]>>(this.API);

    }

}
