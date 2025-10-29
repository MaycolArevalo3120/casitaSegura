import { Component, OnInit,ChangeDetectorRef  } from '@angular/core';
import { FormBuilder, Validators, FormGroup, ReactiveFormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AuthService } from '../../../services/auth.service';
import Swal from 'sweetalert2';
import {FormVisitanteComponent} from "./form-visitante/form-visitante.component";
import { TablaVisitantesComponent } from "./tabla-visitantes/tabla-visitantes.component";


@Component({
  selector: 'app-registro-usuario',
  standalone: true,
  imports: [CommonModule, FormsModule, ReactiveFormsModule, FormVisitanteComponent, TablaVisitantesComponent],
  templateUrl: './registro-usuario.component.html'
})
export default class RegistroUsuarioComponent implements OnInit {
  roles: any[] = [];
  form!: FormGroup; // <- ¡Aquí se declara como propiedad!
 residencia: any[] = [];
  abrirFormularioVisitante = false;
  puedeCrearVisitante = false;
  puedeCrearUsuario = false;
  visitantes: any[] = [];


  constructor(
  private fb: FormBuilder,
  private authService: AuthService,
  private cdr: ChangeDetectorRef // <-- aquí
) {}

  ngOnInit(): void {

    const rol = localStorage.getItem('rol');
    this.puedeCrearVisitante = rol === 'USER' || rol === 'ADMIN';
    this.puedeCrearUsuario = rol === 'ADMIN';
    if (this.puedeCrearVisitante) {
    const idUsuario = localStorage.getItem('idUsuario');
    this.authService.obtenerVisitantesPorUsuario(idUsuario).subscribe(data => {
      this.visitantes = data;
      console.log("desde el on init",this.visitantes);
      this.cdr.detectChanges(); // <- fuerza actualización de la vista
    });
  }

    this.form = this.fb.group({
      username: ['', Validators.required],
      password: ['', Validators.required],
      lastname: ['', Validators.required],
      email: ['', [Validators.required, Validators.email]],
      residencia: [1],
      dpi: ['', Validators.required],
      telefono: ['', Validators.required],
      telefonoEmergencia: ['', Validators.required],
      fechaNacimiento: ['', Validators.required],
      nacionalidad: ['Guatemalteco', Validators.required],
      codigoTelAare: ['+502', Validators.required],
      estado: [true],
      role: [null as number | null, Validators.required],
      tipoQR: ['', Validators.required], // "Permanente" o "Intentos"
      numeroDias: [''] // solo requerido si elige "Intentos"

    });

    this.authService.obtenerRoles().subscribe(data => {
    this.roles = data;
    this.cdr.detectChanges(); // <- fuerza actualización de la vista
  });

    this.authService.obtenerLotesDisponibles().subscribe(data => {
    this.residencia = data;
    this.cdr.detectChanges(); // <- igual aquí
  });
  }

  trackById(index: number, item: any) {
  return item.idRole;
}
actualizarListaVisitantes() {
  const idUsuario = localStorage.getItem('idUsuario');
  this.authService.obtenerVisitantesPorUsuario(idUsuario).subscribe(data => {
    this.visitantes = data;
  });
}



 submit() {
  if (this.form.invalid) return;

  const payload = { ...this.form.value };
  payload.idUsuairoCreacion = Number(localStorage.getItem('idUsuario'));

  // Determinar tipoCodigoQR
  if (payload.tipoQR === 'Permanente') {
    payload.tipoCodigoQR = 'Permanente';
  } else if (payload.tipoQR === 'Días') {
    if (!payload.numeroDias || isNaN(payload.numeroDias)) {
      alert('Por favor ingresa un número válido de días.');
      return;
    }
    payload.tipoCodigoQR = String(payload.numeroDias);
  }

  // Quitar campos que no van en el backend
  delete payload.tipoQR;
  delete payload.numeroDias;

  payload.role = Number(payload.role);

  const idResidencia = this.form.value.residencia;

  this.authService.registrarUsuario(payload).subscribe({
  next: (response: string) => {
    Swal.fire('Éxito', response, 'success');
    this.form.reset();
    this.form.patchValue({
      codigoTelAare: '+502',
      estado: true
    });
    this.authService.actualizar({
      idResidencia: idResidencia,
      estado: 23
    }).subscribe({
      next: () => console.log('Residencia actualizada a estado 23.'),
      error: () => console.error('Error al actualizar la residencia.')
    });
  },
  error: (err) => {
    console.error(err);
    Swal.fire('Error', 'No se pudo registrar el usuario.\n' + err.error, 'error');
  }
});



/*
  this.authService.actualizar({ idResidencia: idResidencia, estado: 2 }).subscribe({
    next: () => alert('Actualización de residencia exitosa'),
    error: () => alert('Error al actualizar residencia.')
  });*/

}

}
