import { Routes } from '@angular/router';

import { authGuard } from './core/guards/auth.guard';
import { guestGuard } from './core/guards/guest.guard';

import { MainLayoutComponent } from './layout/main-layout/main-layout.component';
import { adminGuard } from './core/guards/admin.guard';

export const appRoutes: Routes = [

  // Default
  {
    path: '',
    redirectTo: 'login',
    pathMatch: 'full'
  },

  // Login
  {
    path: 'login',
    canActivate: [guestGuard],
    loadComponent: () =>
      import('./features/auth/login/login.component')
        .then(c => c.LoginComponent)
  },

  // Register
  {
    path: 'register',
    canActivate: [guestGuard],
    loadComponent: () =>
      import('./features/auth/register/register.component')
        .then(c => c.RegisterComponent)
  },

  // Protected Layout
  {
    path: '',
    component: MainLayoutComponent,
    canActivate: [authGuard],

    children: [

      // {
      //   path: 'dashboard',
      //   loadComponent: () =>
      //     import('./features/dashboard/dashboard.component')
      //       .then(c => c.DashboardComponent)
      // },

      
      {
        path: 'dashboard',
        loadComponent: () =>
          import('./features/admin/admin-dashboard/admin-dashboard.component')
            .then(c => c.AdminDashboardComponent)
      },

      {
        path: 'expenses',
        loadComponent: () =>
          import('./features/expense/expense.component')
            .then(c => c.ExpenseComponent)
      },
      {
        path: 'category',
        loadComponent: () =>
          import('./features/category/category.component')
            .then(c => c.CategoryComponent)
      },

      {
        path: 'budget',
        loadComponent: () =>
          import('./features/budget/budget.component')
            .then(c => c.BudgetComponent)
      },

      {
        path: 'reports',
        loadComponent: () =>
          import('./features/reports/reports.component')
            .then(c => c.ReportsComponent)
      },

      {
        path: 'profile',
        loadComponent: () =>
          import('./features/profile/profile.component')
            .then(c => c.ProfileComponent)
      },
       {
  path: 'expense-approval',
  canActivate: [adminGuard],
  loadComponent: () =>
    import('./features/admin/expense-approval/expense-approval.component')
      .then(c => c.ExpenseApprovalComponent)
},

    ]
  },
   

  // Invalid Route
  {
    path: '**',
    redirectTo: 'login'
  }


];