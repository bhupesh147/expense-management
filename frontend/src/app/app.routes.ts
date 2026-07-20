import { Routes } from '@angular/router';

import { authGuard } from './core/guards/auth.guard';
import { guestGuard } from './core/guards/guest.guard';
import { adminGuard } from './core/guards/admin.guard';
import { userGuard } from './core/guards/user.guard';

import { MainLayoutComponent } from './layout/main-layout/main-layout.component';

export const appRoutes: Routes = [

  // ======================================
  // DEFAULT
  // ======================================

  {
    path: '',
    redirectTo: 'login',
    pathMatch: 'full'
  },

  // ======================================
  // AUTH
  // ======================================

  {
    path: 'login',
    canActivate: [guestGuard],
    loadComponent: () =>
      import('./features/auth/login/login.component')
        .then(c => c.LoginComponent)
  },

  {
    path: 'register',
    canActivate: [guestGuard],
    loadComponent: () =>
      import('./features/auth/register/register.component')
        .then(c => c.RegisterComponent)
  },

  // ======================================
  // PROTECTED
  // ======================================

  {
    path: '',
    component: MainLayoutComponent,
    canActivate: [authGuard],

    children: [

      // ==========================
      // USER ROUTES
      // ==========================

      {
        path: 'user/dashboard',
        canActivate: [userGuard],
        loadComponent: () =>
          import('./features/dashboard/dashboard.component')
            .then(c => c.DashboardComponent)
      },

      {
        path: 'expenses',
        canActivate: [userGuard],
        loadComponent: () =>
          import('./features/expense/expense.component')
            .then(c => c.ExpenseComponent)
      },

      {
        path: 'user/reports',
        canActivate: [userGuard],
        loadComponent: () =>
          import('./features/reports/reports.component')
            .then(c => c.ReportsComponent)
      },

      // ==========================
      // ADMIN ROUTES
      // ==========================

      {
        path: 'admin/dashboard',
        canActivate: [adminGuard],
        loadComponent: () =>
          import('./features/admin/admin-dashboard/admin-dashboard.component')
            .then(c => c.AdminDashboardComponent)
      },

      {
        path: 'expense-approval',
        canActivate: [adminGuard],
        loadComponent: () =>
          import('./features/admin/expense-approval/expense-approval.component')
            .then(c => c.ExpenseApprovalComponent)
      },

      {
        path: 'category',
        canActivate: [adminGuard],
        loadComponent: () =>
          import('./features/category/category.component')
            .then(c => c.CategoryComponent)
      },

      {
        path: 'admin/reports',
        canActivate: [adminGuard],
        loadComponent: () =>
          import('./features/reports/reports.component')
            .then(c => c.ReportsComponent)
      },

      // ==========================
      // COMMON ROUTE
      // ==========================

      {
        path: 'profile',
        loadComponent: () =>
          import('./features/profile/profile.component')
            .then(c => c.ProfileComponent)
      }

    ]
  },

  // ======================================
  // INVALID ROUTE
  // ======================================

  {
    path: '**',
    redirectTo: 'login'
  }

];