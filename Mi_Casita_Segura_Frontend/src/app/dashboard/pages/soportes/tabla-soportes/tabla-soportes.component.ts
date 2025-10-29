import { Component, Input, Output, EventEmitter } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-tabla-soportes',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './tabla-soportes.component.html',
})
export class TablaSoportesComponent {
  rol: string = localStorage.getItem('rol') || '';
  rolReal: boolean = this.rol === 'SOPORTE';
  @Output() atender = new EventEmitter<any>();
  private _datos: any[] = [];

@Input()
set datos(value: any[]) {
  this._datos = [...value]; // clona para garantizar cambio
}

get datos(): any[] {
  return this._datos;
}


  marcarAtendido(soporte: any) {
    this.atender.emit(soporte);
  }
}
