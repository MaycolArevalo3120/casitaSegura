import { CommonModule } from '@angular/common';
import {ChangeDetectorRef, Component, OnInit} from '@angular/core';
import { FormBuilder, FormGroup, FormsModule, ReactiveFormsModule, Validators } from '@angular/forms';
import { ReservacionesService } from '../../../services/reservaciones.service';
import Swal from "sweetalert2";

@Component({
  selector: 'app-reservacion',
  templateUrl: './reservaciones.component.html',
  standalone: true,
  imports: [CommonModule, FormsModule, ReactiveFormsModule]
})
export default class ReservacionesComponent implements OnInit {
  form!: FormGroup;
  areaDisponible: any[] = [];

  constructor(
    private fb: FormBuilder,
    private reservacionesService: ReservacionesService,
    private cdr: ChangeDetectorRef // <-- aquí
  ) {}

  ngOnInit(): void {
    this.form = this.fb.group({
      fechaInicio: ['', Validators.required],
      fechaFin: ['', Validators.required],
      motivoReservacion: ['', [Validators.required, Validators.minLength(5)]],
      idTipoReservacion: [null, Validators.required] // combobox
    });
    this.consultarAreas();
    this.cdr.detectChanges();
  }

  async consultarAreas(): Promise<void> {
  console.log('Consultando áreas disponibles...');

    this.reservacionesService.obtenerAreasDisponibles().subscribe({
      next: (data) => {
        if (!data || data.length === 0) {
          this.areaDisponible = [];
          Swal.fire('Sin resultados', 'No se encontraron áreas disponibles.', 'warning');
        } else {
          this.areaDisponible = data;
        }
      },
      error: (err) => {
        Swal.fire('Error', 'Error al consultar áreas.', 'error');
      }
    });
    this.cdr.detectChanges();
}


  submit(): void {
    console.log(this.form.value);
    if (this.form.invalid) {
      Swal.fire('Campos vacios', 'Es necesario que llene todos los campos.', 'warning');
      return
    };

    const usuarioString = parseInt(<string>localStorage.getItem('idUsuario') );
    const payload = {
      ...this.form.value,
      idUsuario: usuarioString,
      estado: 19
    };

    this.reservacionesService.crearReservacon(payload).subscribe({
      next: (response: string) => {
        Swal.fire('Éxito', response, 'success');
        this.form.reset();
        this.areaDisponible = [];
        this.consultarAreas();
      },
      error: (err) => {
        console.error(err);
        Swal.fire('Error', 'No se pudo registrar la reservación.\n' + err.error, 'error');
      }
    });
  }
}
