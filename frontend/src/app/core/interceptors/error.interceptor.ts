import { HttpErrorResponse, HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import { Router } from '@angular/router';
import { catchError, throwError } from 'rxjs';

import { SnackbarService } from '../services/snackbar.service';
import { AuthService } from '../services/auth.service';

export const errorInterceptor: HttpInterceptorFn = (req, next) => {

  const snackbar = inject(SnackbarService);

  const router = inject(Router);

  const authService = inject(AuthService);

  return next(req).pipe(

    catchError((error: HttpErrorResponse) => {

      switch (error.status) {

        case 0:

          snackbar.error('Unable to connect to server.');

          break;

        case 400:

          snackbar.warning(error.error?.message || 'Bad Request');

          break;

        case 401:

          snackbar.error('Session expired. Please login again.');

          authService.logout();

          router.navigate(['/login']);

          break;

        case 403:

          snackbar.error('Access denied.');

          router.navigate(['/access-denied']);

          break;

        case 404:

          snackbar.warning('Requested resource not found.');

          break;

        case 500:

          snackbar.error('Internal server error.');

          break;

        default:

          snackbar.error(

            error.error?.message ||

            'Something went wrong.'

          );

      }

      return throwError(() => error);

    })

  );

};