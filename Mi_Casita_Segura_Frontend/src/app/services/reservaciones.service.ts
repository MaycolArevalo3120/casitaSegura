import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

export interface Reservacion {
  idTipoReservacion: number;
  idUsuario: number;
  fechaInicio: string;       // formato ISO (yyyy-MM-dd)
  fechaFin: string;
  motivoReservacion: string;
  estado: number;
}

export interface AreaDisponible {
  tipoReservacion: number;
  descripcion: string;
}

@Injectable({
  providedIn: 'root'
})
export class ReservacionesService {
  private readonly apiUrl = 'https://micasitaseguraback-dqfufpbdg3fjasds.canadacentral-01.azurewebsites.net/api/reservaciones';
  //private readonly apiUrl = 'https://micasitaseguraback-dqfufpbdg3fjasds.canadacentral-01.azurewebsites.net/api/reservaciones'//environment.apiUrl;

  constructor(private http: HttpClient) {}

  // POST: Crear reservación
  crearReservacon(reservacion: Reservacion): Observable<any> {
    return this.http.post(`${this.apiUrl}/crear`, reservacion, {
      responseType: 'text'
    });
  }

  // GET: Obtener áreas disponibles
  obtenerAreasDisponibles(): Observable<AreaDisponible[]> {
    return this.http.get<AreaDisponible[]>(`${this.apiUrl}/areasDisponibles`);
  }

  // (Opcional) GET: Listar reservaciones
  listarReservaciones(): Observable<Reservacion[]> {
    return this.http.get<Reservacion[]>(`${this.apiUrl}/listar`);
  }
}
