import { Component, EventEmitter, OnInit, Output, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-form-soporte',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './form-soporte.component.html',
})
export class FormSoporteComponent implements OnInit{
  private http = inject(HttpClient);

  @Output() creado = new EventEmitter<void>();

  soporte = {
    asunto: '',
    descripcion: '',
    estado: 0,
    usuarioCreacion: 0,
    idUsuario: 0,
    fechaCreacion: ''
  };

  ngOnInit(): void {
    const user = JSON.parse(localStorage.getItem('idUsuario')!);
    this.soporte.usuarioCreacion = user;
    this.soporte.idUsuario = user;
    this.soporte.fechaCreacion = new Date().toISOString();
  }

  guardar() {
    debugger
    this.http.post('https://micasitaseguraback-dqfufpbdg3fjasds.canadacentral-01.azurewebsites.net/api/soportes/crear', this.soporte).subscribe(() => {
      this.creado.emit();
      this.soporte.asunto = '';
      this.soporte.descripcion = '';
    });
  }
}
