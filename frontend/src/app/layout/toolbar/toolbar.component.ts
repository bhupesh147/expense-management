import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, NavigationEnd, RouterModule } from '@angular/router';
import { filter } from 'rxjs';

import { MatIconModule } from '@angular/material/icon';
import { MatMenuModule } from '@angular/material/menu';
import { MatButtonModule } from '@angular/material/button';
import { MatDividerModule } from '@angular/material/divider';

import { AuthService } from '../../core/services/auth.service';

@Component({
  selector: 'app-toolbar',
  standalone: true,
  imports: [
    CommonModule,
    MatIconModule,
    MatMenuModule,
    MatButtonModule,
    CommonModule,
    RouterModule,
    MatDividerModule,
  ],
  templateUrl: './toolbar.component.html',
  styleUrls: ['./toolbar.component.scss']
})
export class ToolbarComponent implements OnInit {

  private authService = inject(AuthService);
  private router = inject(Router);

  pageTitle = 'Dashboard';
  pageSubtitle = 'Overview';

  user = {
    fullName: '',
    role: '',
    avatar: ''
  };

  ngOnInit(): void {

    this.loadUser();

    this.updateToolbar(this.router.url);

    this.router.events
      .pipe(filter(event => event instanceof NavigationEnd))
      .subscribe(event => {

        const navigation = event as NavigationEnd;

        this.updateToolbar(navigation.urlAfterRedirects);

      });

  }

  private loadUser(): void {

    const currentUser = this.authService.getCurrentUser();

    if (!currentUser) {
      return;
    }

    this.user.fullName = currentUser.fullName;

    this.user.role = currentUser.roles.join(', ');

    this.user.avatar =
      currentUser.fullName.charAt(0).toUpperCase();

  }

  private updateToolbar(url: string): void {

    switch (url) {

      case '/dashboard':
        this.pageTitle = 'Dashboard';
        this.pageSubtitle = 'Overview';
        break;

      case '/expenses':
        this.pageTitle = 'Expense Management';
        this.pageSubtitle = 'Manage Expenses';
        break;

      case '/category':
        this.pageTitle = 'Categories';
        this.pageSubtitle = 'Manage Categories';
        break;

      case '/budget':
        this.pageTitle = 'Budget';
        this.pageSubtitle = 'Budget Planning';
        break;

      case '/reports':
        this.pageTitle = 'Reports';
        this.pageSubtitle = 'Analytics & Reports';
        break;

      case '/expense-approval':
        this.pageTitle = 'Expense Approval';
        this.pageSubtitle = 'Approve or Reject Expenses';
        break;

      case '/profile':
        this.pageTitle = 'Profile';
        this.pageSubtitle = 'Account Settings';
        break;

      default:
        this.pageTitle = 'Expense Management';
        this.pageSubtitle = '';
    }

  }

  logout(): void {

    this.authService.logout();

    this.router.navigate(['/login']);

  }

}