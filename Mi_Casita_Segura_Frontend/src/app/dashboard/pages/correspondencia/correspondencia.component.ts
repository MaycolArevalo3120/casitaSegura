// src/app/pages/correspondencia/correspondencia.component.ts
import {ChangeDetectorRef, Component, OnInit} from '@angular/core';
import {CorrespondenciaDTO} from "../../../interfaces/CorrespondenciaDTO";
import {CorrespondenciaService} from "../../../services/correspondencia.service";
import {FormsModule} from "@angular/forms";
import {NgForOf, NgIf} from "@angular/common";
import {CatalogosService} from "../../../services/catalogo.service";

@Component({
  selector: 'app-correspondencia',
  templateUrl: './correspondencia.component.html',
  standalone: true,
  imports: [FormsModule, NgIf, NgForOf],
})
export default class CorrespondenciaComponent implements OnInit{
  criterio = { correo: '', dpi: '', telefono: '' };
  usuario: any = null;
  remitentes: any[] = [];
  readonly ID_REMITENTE_CATALOGO = 15; // Cambia por el ID real de tu catálogo de remitentes
  modoEntregaCatalogo: any[] = [];
  readonly ID_MODO_ENTREGA_CATALOGO = 16; // ← ID de catálogo para modo de entrega

  correspondencia: CorrespondenciaDTO = {
    descripcion: '',
    remitente: 0,
    modoEntrega: 0,
    idEmpleadoResibe: 0,
    idResidente: 0,
    idUsuario: 0,
  };

  constructor(private service: CorrespondenciaService, private cdr: ChangeDetectorRef, private catalogoService:CatalogosService) {}
  ngOnInit(): void {
    this.catalogoService.getDetallePorCatalogo(this.ID_REMITENTE_CATALOGO).subscribe({
      next: (res) => this.remitentes = res,
      error: () => alert('Error cargando catálogo de remitentes')
    });
    this.cdr.detectChanges();
    this.catalogoService.getDetallePorCatalogo(this.ID_MODO_ENTREGA_CATALOGO).subscribe({
      next: (res) => this.modoEntregaCatalogo = res,
      error: () => alert('Error cargando modos de entrega')
    });
    this.cdr.detectChanges();
  }
  buscarUsuario() {
    this.service.buscarUsuario(this.criterio).subscribe({
      next: (res) => {
        console.log(res);
        this.usuario = res;
        const idUsuarioActual = this.obtenerIdActual();
        this.correspondencia.idEmpleadoResibe = idUsuarioActual;
        this.correspondencia.idUsuario = idUsuarioActual;
        this.correspondencia.idResidente = res.idUsuario;
        this.cdr.detectChanges();     // Forzar renderizado inmediato
      },
      error: () => alert('Usuario no encontrado'),
    });
  }

  registrar() {
    this.service.registrarCorrespondencia(this.correspondencia).subscribe({
      next: () => {
        alert('Correspondencia registrada correctamente');
        this.resetForm();
        this.cdr.detectChanges();     // Forzar renderizado inmediato
      },
      error: () => alert('Error al registrar correspondencia'),
    });
  }

  obtenerIdActual(): number {
    const token = localStorage.getItem('jwt');
    if (!token) return 0;
    const payload = JSON.parse(atob(token.split('.')[1]));
    this.cdr.detectChanges();     // Forzar renderizado inmediato
    return payload.idUsuario;
  }

  resetForm() {
    this.usuario = null;
    this.criterio = { correo: '', dpi: '', telefono: '' };
    this.correspondencia = {
      descripcion: '',
      remitente: 0,
      modoEntrega: 0,
      idEmpleadoResibe: 0,
      idResidente: 0,
      idUsuario: 0,
    };
  }
}
