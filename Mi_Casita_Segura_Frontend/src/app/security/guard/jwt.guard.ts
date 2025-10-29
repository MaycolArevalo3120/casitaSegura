import { CanActivateFn, Router } from '@angular/router';
import { StorageService } from '../../services/storage.service';
import { inject, Injectable } from '@angular/core';
import Swal from 'sweetalert2';

@Injectable({
  providedIn: 'root',  // Esto asegura que el guard se registre como proveedor global
})
export default class UserGuardGuard {
  constructor(private storageService: StorageService, public router: Router) {}

  canActivate(): boolean {
    // Obtener el token JWT del localStorage usando el servicio
    const token = this.storageService.getItem('jwt');
    
    if (!token) {
      // Si no hay token, mostramos el mensaje de error y redirigimos al login
      Swal.fire({
        icon: 'error',
        title: 'Oops...',
        text: 'No se ha registrado',
      });
      this.router.navigate(['/login']);
      return false;
    } else {
      return true;
    }
  }
}

export const jwtGuard: CanActivateFn = (route, state) => {
  return inject(UserGuardGuard).canActivate();
};

