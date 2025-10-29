// pagos.service.ts
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class PagosService {
  //private readonly apiUrl = 'https://micasitaseguraback-dqfufpbdg3fjasds.canadacentral-01.azurewebsites.net/api'//environment.apiUrl;
  private apiUrl = 'https://micasitaseguraback-dqfufpbdg3fjasds.canadacentral-01.azurewebsites.net/api';

  constructor(private http: HttpClient) {}

  listarCobrosPendientesPorResidencia(idResidencia: number): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiUrl}/cobros/pendientes/residencia/${idResidencia}`);
  }

  pagarCobros(payload: any): Observable<string> {
    return this.http.post(`${this.apiUrl}/pagos/pagarPorCobro`, payload,{
      responseType: 'text'
    });
  }
}
