import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterModule } from '@angular/router';
import { MatIconModule } from '@angular/material/icon';
import { MatTooltipModule } from '@angular/material/tooltip';

import { AuthService } from '../../core/services/auth.service';
import { SidebarMenu } from '../../core/models/sidebar-menu';

@Component({
  selector: 'app-sidebar',
  standalone: true,
  imports: [
    CommonModule,
    RouterModule,
    MatIconModule,
    MatTooltipModule
  ],
  templateUrl: './sidebar.component.html',
  styleUrls: ['./sidebar.component.scss']
})
export class SidebarComponent {

  private authService = inject(AuthService);
  private router = inject(Router);

  collapsed = false;

  private allMenus: SidebarMenu[] = [

    {
      title: 'Dashboard',
      icon: 'dashboard',
      route: '/dashboard',
      section: 'MAIN'
    },

    {
      title: 'Expenses',
      icon: 'receipt_long',
      route: '/expenses',
      section: 'EXPENSES',
      roles: ['USER']
    },

    {
      title: 'Expense Approval',
      icon: 'fact_check',
      route: '/expense-approval',
      section: 'MANAGEMENT',
      roles: ['ADMIN']
    },

    {
      title: 'Categories',
      icon: 'sell',
      route: '/category',
      section: 'MANAGEMENT',
      roles: ['ADMIN']
    },

    {
      title: 'Reports',
      icon: 'bar_chart',
      route: '/reports',
      section: 'ANALYTICS'
    }

  ];

  menus = this.allMenus.filter(menu =>
    !menu.roles ||
    menu.roles.some(role => this.authService.hasRole(role))
  );

  sections = ['MAIN', 'EXPENSES', 'MANAGEMENT', 'ANALYTICS'];

  getMenus(section: string): SidebarMenu[] {
    return this.menus.filter(menu => menu.section === section);
  }

  toggleSidebar(): void {
    this.collapsed = !this.collapsed;
  }

  logout(): void {
    this.authService.logout();
    this.router.navigate(['/login']);
  }

}