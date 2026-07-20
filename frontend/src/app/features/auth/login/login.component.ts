import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, RouterModule } from '@angular/router';

import { MatCardModule } from '@angular/material/card';
import { MatCheckboxModule } from '@angular/material/checkbox';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { AuthService } from '../../../core/services/auth.service';
import { SnackbarService } from '../../../core/services/snackbar.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [
    CommonModule,
    ReactiveFormsModule,
    RouterModule,
    MatCardModule,
    MatCheckboxModule,
    MatButtonModule,
    MatIconModule
  ],
  templateUrl: './login.component.html',
  styleUrl: './login.component.scss'
})
export class LoginComponent {

  hidePassword = true;

  constructor(
  private authService: AuthService,
  private router: Router,
  private snackbar: SnackbarService
) {}

  loginForm = new FormGroup({
    username: new FormControl('', Validators.required),
    password: new FormControl('', Validators.required)
  });

  onLogin(): void {

  if (this.loginForm.invalid) {

    this.loginForm.markAllAsTouched();

    return;

  }

  this.authService.login({

    username: this.loginForm.value.username!,

    password: this.loginForm.value.password!

  }).subscribe({

    next: (response) => {


      console.log(response);

    this.snackbar.success(response.message);

        if (this.authService.hasRole('ADMIN')) {
    this.router.navigate(['/admin/dashboard']);
  } else {
    this.router.navigate(['/user/dashboard']);
  }

    },

    error: (error) => {

    }

  });

}

}