import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({ providedIn: 'root' })
export class MovimientosService {
  constructor(private http: HttpClient) {}

  obtenerResumenPorFecha(fecha: string) {
    return this.http.get<any[]>(`https://micasitaseguraback-dqfufpbdg3fjasds.canadacentral-01.azurewebsites.net/api/movimientos/resumen/${fecha}`);
  }
  obtenerResumenIngresosEgresos(inicio: string, fin: string) {
    return this.http.get<any[]>(`https://micasitaseguraback-dqfufpbdg3fjasds.canadacentral-01.azurewebsites.net/api/movimientos/resumen/ingresos-egresos?inicio=${inicio}&fin=${fin}`);
  }


}
