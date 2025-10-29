import { ApplicationConfig, provideZoneChangeDetection } from '@angular/core';
import { provideRouter } from '@angular/router';

import { routes } from './app.routes';
import { provideClientHydration } from '@angular/platform-browser';
import { provideAnimationsAsync } from '@angular/platform-browser/animations/async';
import { provideHttpClient, withInterceptors } from '@angular/common/http';
import { customInterceptor } from './security/interceptor/custom.interceptor';
import { authErrorInterceptor } from './security/interceptor/auth-error-interceptor.interceptor';
import {loadingInterceptor} from "./security/interceptor/loading.interceptor";

export const appConfig: ApplicationConfig = {
  providers: [
    provideZoneChangeDetection({ eventCoalescing: true }),
    provideRouter(routes),
    provideClientHydration(),
    provideAnimationsAsync(), provideHttpClient(withInterceptors([customInterceptor,        // 1️⃣ primero: agrega el token
    authErrorInterceptor,loadingInterceptor  ]))
  ]
};
