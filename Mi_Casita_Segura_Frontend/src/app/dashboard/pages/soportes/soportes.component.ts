import { Component, OnInit, OnDestroy, ChangeDetectorRef } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { CommonModule } from '@angular/common';
import { TablaSoportesComponent } from './tabla-soportes/tabla-soportes.component';
import { Subscription } from 'rxjs';
import { FormsModule } from '@angular/forms';
import { FormSoporteComponent } from './form-soporte/form-soporte.component';
import { environment } from '../../../../environments/environment';

@Component({
  selector: 'app-soportes',
  standalone: true,
  imports: [CommonModule, TablaSoportesComponent, FormsModule,FormSoporteComponent],
  templateUrl: './soportes.component.html',
  styleUrl: './soportes.component.css',
})
export default class SoportesComponent implements OnInit, OnDestroy {
  //private readonly apiUrl = 'https://micasitaseguraback-dqfufpbdg3fjasds.canadacentral-01.azurewebsites.net/api'//environment.apiUrl;
  private readonly apiUrl = environment.apiUrl;
  soporte = {
    asunto: '',
    descripcion: '',
    estado: 0,
    usuarioCreacion: 0,
    idUsuario: 0,
    fechaCreacion: ''
  };

  constructor(private http: HttpClient, private cdr: ChangeDetectorRef) {}

  esSoporte = false;
  userId = 0;
  rol = '';
  datosCargados = false;

  misSoportes: any[] = [];
  pendientes: any[] = [];
  atendidos: any[] = [];

  private sub!: Subscription;

  ngOnInit(): void {
    console.log('ngOnInit ejecutado');

    const id = localStorage.getItem('idUsuario');
    this.userId = id ? Number(id) : 0;
    this.rol = localStorage.getItem('rol') || '';
    this.esSoporte = this.rol === 'SOPORTE';

    console.log('Usuario:', this.userId, 'Rol:', this.rol, 'Es soporte:', this.esSoporte);

    if (this.esSoporte) {
      this.cargarPendientes();
      this.cargarAtendidos();
    } else {
      this.cargarMisSoportes();
    }
  }

  ngOnDestroy(): void {
    this.sub?.unsubscribe();
  }

  cargarMisSoportes() {
    console.log('Cargando soportes del usuario', this.userId);

    this.http.get<any[]>(`${this.apiUrl}/soportes/listar/${this.userId}?rol=${this.rol}`)
      .subscribe({
        next: (data) => {
          console.log('Soportes recibidos:', data);
          this.misSoportes = [...data]; // Forzar cambio de referencia
          this.datosCargados = true;
          this.cdr.detectChanges();     // Forzar renderizado inmediato
        },
        error: (err) => {
          console.error('Error al obtener soportes:', err);
          this.datosCargados = true;
          this.cdr.detectChanges();
        }
      });
  }

  cargarPendientes() {
  this.http.get<any[]>(`${this.apiUrl}/soportes/pendientes`)
    .subscribe({
      next: (data) => {
        this.pendientes = [...data];  // cambiar referencia
        this.cdr.detectChanges();     // forzar actualización
      },
      error: (err) => {
        console.error('Error al cargar pendientes:', err);
      }
    });
}


  cargarAtendidos() {
  this.http.get<any[]>(`${this.apiUrl}/soportes/atendidos`)
    .subscribe({
      next: (data) => {
        this.atendidos = [...data];   // cambiar referencia
        this.cdr.detectChanges();     // forzar actualización
      },
      error: (err) => {
        console.error('Error al cargar atendidos:', err);
      }
    });
}


  atenderSoporte(soporte: any) {
  soporte.estado = 1;
  soporte.usuarioModificacion = this.userId;
  soporte.fechaModificacion = new Date().toISOString();

  this.http.put(`${this.apiUrl}/soportes/actualizar`, soporte)
    .subscribe(() => {
      this.cargarPendientes();
      this.cargarAtendidos();
      this.cdr.detectChanges(); // útil si quieres reflejar cambios inmediatos
    });
}


  guardarSoporte() {
  this.soporte.usuarioCreacion = this.userId;
  this.soporte.idUsuario = this.userId;
  this.soporte.fechaCreacion = new Date().toISOString();

  this.http.post(`${this.apiUrl}/soportes/crear`, this.soporte)
    .subscribe(() => {
      this.actualizarListado();
      this.soporte.asunto = '';
      this.soporte.descripcion = '';
      this.cdr.detectChanges(); // refleja el reset del form
    });
}


  actualizarListado() {
    this.cargarMisSoportes();
  }
}
