import { HttpInterceptorFn } from '@angular/common/http';
import { StorageService } from '../../services/storage.service';
import { inject } from '@angular/core';

export const customInterceptor: HttpInterceptorFn = (req, next) => {
  // Inyectamos el StorageService para acceder a localStorage de forma segura
  const storageService = inject(StorageService);

  // Obtenemos el token de localStorage usando el servicio
  const myToken = storageService.getItem('jwt');

  if (myToken) {
    // Clonamos la solicitud y añadimos el token en los headers
    const cloneRequest = req.clone({
      setHeaders: {
        Authorization: `Bearer ${myToken}`
      }
    });
    return next(cloneRequest);
  }

  // Si no hay token, pasamos la solicitud original
  return next(req);
};