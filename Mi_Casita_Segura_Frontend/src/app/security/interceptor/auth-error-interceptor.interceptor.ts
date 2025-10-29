import { HttpErrorResponse, HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import Swal from 'sweetalert2';
import { Router } from '@angular/router';
import { StorageService } from '../../services/storage.service';
import { catchError } from 'rxjs/operators';
import { throwError } from 'rxjs';

export const authErrorInterceptor: HttpInterceptorFn = (req, next) => {
  const router = inject(Router);
  const storageService = inject(StorageService);

  return next(req).pipe(
    catchError((error: HttpErrorResponse) => {
      if (error.status === 401) {
        Swal.fire({
          icon: 'warning',
          title: 'Sesión expirada',
          text: 'Tu sesión ha expirado. Por favor, inicia sesión nuevamente.',
          confirmButtonText: 'Iniciar sesión'
        }).then(() => {
          localStorage.clear(); 
          router.navigate(['/login']);
        });
      }

      return throwError(() => error);
    })
  );
};
