import { CommonModule } from '@angular/common';
import { Component, inject, OnInit } from '@angular/core';
import { Router, RouterModule } from '@angular/router';
import { routes } from '../../app.routes';
import { StorageService } from '../../services/storage.service';

@Component({
  selector: 'app-sidemenu',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './sidemenu.component.html',
  styleUrl: './sidemenu.component.css'
})
export default class SidemenuComponent implements OnInit {
  sidebarOpen = false;

  private readonly router = inject(Router);
  isMenuVisible: boolean = true;
  nombreUser: string | undefined;
  rolUsuario: string | null = null;
  menuItems: any[] = [];

  constructor(private readonly storage: StorageService) {}

  ngOnInit(): void {
    this.nombreUser = localStorage.getItem('nombre') ?? undefined;
    this.rolUsuario = localStorage.getItem('rol');

    this.menuItems = this.obtenerRutasVisiblesPorRol(this.rolUsuario);
  }

  /**
   * Retorna las rutas visibles según el rol del usuario.
   */
  obtenerRutasVisiblesPorRol(rol: string | null): any[] {
    // Encuentra el grupo de rutas 'dashboard'
    const dashboardRoute = routes.find(r => r.path === 'dashboard');
    const rutasDashboard = dashboardRoute?.children ?? [];

    // Define las rutas permitidas por cada rol
    const permisosPorRol: Record<string, string[]> = {
      ADMIN: rutasDashboard.map(r => r.path!), // acceso a todas
      USER: ['soportes','reservaciones', 'pagos', 'chat','registro-usuario'],
      GUARDIA_EMERGENCIAS: ['camaras', 'chat'],
      SOPORTE: ['soportes'],
      CARTERO: ['correspondencia'],
    };

    const permitidas = permisosPorRol[rol || ''] ?? [];

    // Filtra solo las rutas que puede ver ese rol
    return rutasDashboard.filter(r => permitidas.includes(r.path!));
  }

  toggleMenu() {
    this.isMenuVisible = !this.isMenuVisible;
  }

  logOut() {
    this.router.navigate(['/portada']);
    localStorage.clear();
  }
}
