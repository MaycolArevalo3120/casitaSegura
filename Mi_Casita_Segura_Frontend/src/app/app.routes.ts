import { Routes } from '@angular/router';
import { jwtGuard } from './security/guard/jwt.guard';

export const routes: Routes = [
  // 🔹 Páginas públicas
  {
    path: '',
    title: 'Portada',
    loadComponent: () => import('./dashboard/pages/portada/portada.component'),
  },
  {
    path: 'inmobiliaria',
    title: 'Inmobiliaria',
    loadComponent: () => import('./dashboard/pages/portada/inmobiliaria/inmobiliaria.component'),
  },
  {
    path: 'areas-verdes',
    title: 'Áreas Verdes',
    loadComponent: () => import('./dashboard/pages/portada/areas-verdes/areas-verdes.component'),
  },
  {
    path: 'amenidades',
    title: 'Amenidades',
    loadComponent: () => import('./dashboard/pages/portada/amenidades/amenidades.component'),
  },
  {
    path: 'ubicacion',
    title: 'Ubicación',
    loadComponent: () => import('./dashboard/pages/portada/ubicacion/ubicacion.component'),
  },
  {
    path: 'nosotros',
    title: 'Nosotros',
    loadComponent: () => import('./dashboard/pages/portada/nosotros/nosotros.component'),
  },

  // 🔹 Sección protegida (requiere autenticación)
  {
    path: 'dashboard',
    loadComponent: () => import('./dashboard/dashboard.component'),
    canActivate: [jwtGuard],
    children: [
      {
        path: 'camaras',
        title: 'Cámaras',
        loadComponent: () => import('./dashboard/pages/pruebas/pruebas.component'),
      },
      {
        path: 'registro-usuario',
        title: 'Registro Usuario',
        loadComponent: () => import('./dashboard/pages/registro-usuario/registro-usuario.component'),
      },
      {
        path: 'reservaciones',
        title: 'Reservaciones',
        loadComponent: () => import('./dashboard/pages/reservaciones/reservaciones.component'),
      },
      {
        path: 'soportes',
        title: 'Soportes',
        loadComponent: () => import('./dashboard/pages/soportes/soportes.component'),
      },
      {
        path: 'pagos',
        title: 'Pagos',
        loadComponent: () => import('./dashboard/pages/pagos/pagos.component'),
      },
      {
        path: 'chat',
        title: 'Chat',
        loadComponent: () => import('./dashboard/pages/chat/chat.component'),
      },
      {
        path: 'grafica-movimientos',
        title: 'Gráfica Movimientos',
        loadComponent: () => import('./dashboard/pages/grafica-movimientos/grafica-movimientos.component'),
      },
      {
        path: 'correspondencia',
        title: 'Correspondencia',
        loadComponent: () => import('./dashboard/pages/correspondencia/correspondencia.component'),
      },
    ],
  },

  // 🔹 Login
  {
    path: 'login',
    title: 'Login',
    loadComponent: () => import('./dashboard/pages/login/login.component'),
  },

  // 🔹 Redirección por defecto
  {
    path: '**',
    redirectTo: '',
    pathMatch: 'full',
  },
];
