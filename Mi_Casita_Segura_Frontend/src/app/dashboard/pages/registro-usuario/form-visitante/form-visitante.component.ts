import { Component, EventEmitter, Output } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import Swal from 'sweetalert2';
import { environment } from '../../../../../environments/environment';
import { AuthService } from '../../../../services/auth.service';

@Component({
  selector: 'app-form-visitante',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './form-visitante.component.html',
})
export class FormVisitanteComponent {
  @Output() cerrar = new EventEmitter<void>();
  @Output() visitanteCreado = new EventEmitter<void>();

  //private readonly apiUrl = 'https://micasitaseguraback-dqfufpbdg3fjasds.canadacentral-01.azurewebsites.net/api'//environment.apiUrl;
    private readonly apiUrl = environment.apiUrl;

  visitante = {
    username: '',
    email: '',
    telefono: '',
    tipoQR: ''
  };

  constructor(private http: HttpClient, private authService: AuthService) {}

  guardar() {
    if (!this.visitante.username || !this.visitante.email || !this.visitante.telefono || !this.visitante.tipoQR) {
      Swal.fire('Error', 'Completa todos los campos', 'error');
      return;
    }

    const payload = {
      ...this.visitante,
      password: '0', // No se asigna
      lastname: this.visitante.username, // Asignar el username como lastname
      dpi: null,
      telefonoEmergencia: null,
      fechaNacimiento: null,
      nacionalidad: 'Guatemalteco',
      codigoTelAare: '+502',
      estado: true,
      role: 5, // ID del rol VISITANTE (ajusta según tu base de datos)
      idUsuairoCreacion: Number(localStorage.getItem('idUsuario')),
      residencia: 1, // Asignar un ID genérico o cargarlo si deseas seleccionar
      tipoCodigoQR: this.visitante.tipoQR
    };

    this.authService.registrarUsuario(payload).subscribe({
      next: (response: string) => {
        Swal.fire('Éxito', 'Visitante registrado', 'success');
        this.visitante = { username: '', email: '', telefono: '', tipoQR: '' };
        this.visitanteCreado.emit();  // 👈 Notificar al padre
        this.cerrar.emit();
      },
      error: (err) => {
        console.error(err);
        Swal.fire('Error', 'No se pudo registrar el visitante.', 'error');
      }
    });
  }
}
