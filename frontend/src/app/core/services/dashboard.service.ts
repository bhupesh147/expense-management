import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { map, Observable } from 'rxjs';
import { UserDashboardResponse } from '../models/user-dashboard/user-dashboard-response';
import { ApiResponse } from '../models/api-response';
import { environment } from '../../../environments/environment';
import { AdminDashboardResponse } from '../models/admin-dashboard-response';


@Injectable({
  providedIn: 'root'
})
export class DashboardService {

  private http = inject(HttpClient);


  getUserDashboard(): Observable<UserDashboardResponse> {

    return this.http
        .get<ApiResponse<UserDashboardResponse>>(
            `${environment.apiUrl}/dashboard/user`
        )
        .pipe(
            map(response => response.data)
        );

}

getAdminDashboard() {

  return this.http.get<ApiResponse<AdminDashboardResponse>>(
      `${environment.apiUrl}/dashboard/admin`
  ).pipe(
      map(response => response.data)
  );

}

}