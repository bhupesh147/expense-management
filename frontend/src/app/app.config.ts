import { ApplicationConfig } from '@angular/core';
import { provideAnimations } from '@angular/platform-browser/animations';
import { provideHttpClient, withInterceptors } from '@angular/common/http';
import { provideRouter } from '@angular/router';

import { appRoutes } from './app.routes';
import { jwtInterceptor } from './core/interceptors/jwt.interceptor';
import { loadingInterceptor } from './core/interceptors/loading.interceptor';
import { errorInterceptor } from './core/interceptors/error.interceptor';


export const appConfig: ApplicationConfig = {

  providers: [

    provideRouter(appRoutes),

    provideAnimations(),

    provideHttpClient(
      withInterceptors([
        loadingInterceptor,
        jwtInterceptor,
         errorInterceptor
      ])
    )

  ]

};