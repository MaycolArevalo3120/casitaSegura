import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
// Define or import the Reservacion interface
export interface Reservacion {
  // Add appropriate fields here, for example:
  id?: number;
  fecha: string;
  area: string;
  usuarioId: number;
  // Add other fields as needed
}

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  reservarArea(payload: any) {
    throw new Error('Method not implemented.');
  }
  listarReservaciones() {
    throw new Error('Method not implemented.');
  }
  //private readonly apiUrl = 'https://micasitaseguraback-dqfufpbdg3fjasds.canadacentral-01.azurewebsites.net/api'//environment.apiUrl;
  private readonly apiUrl = environment.apiUrl;

  constructor(private http: HttpClient) {}

  registrarUsuario(data: any) {
  return this.http.post(this.apiUrl + '/auth/register', data, {
    responseType: 'text'
  });
}

  obtenerRoles() {
    return this.http.get<any[]>(this.apiUrl + '/rol/listar');
  }

  listarResidencias(){
    return this.http.get<any[]>(this.apiUrl + '/residencia/listar');
  }
  obtenerLotesDisponibles(): Observable<string[]> {
    return this.http.get<string[]>(`${this.apiUrl}/residencia/listar`);
  }

  actualizar(data: any){
    return this.http.put(this.apiUrl + '/residencia/actualizar', data);
  }
  obtenerVisitantesPorUsuario(idUsuario: string | null) {
  return this.http.get<any[]>(`${this.apiUrl}/auth/visitantes/${idUsuario}`);
}



}
