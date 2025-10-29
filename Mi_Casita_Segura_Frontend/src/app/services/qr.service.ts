import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class QrService {
  //private readonly apiUrl = 'https://micasitaseguraback-dqfufpbdg3fjasds.canadacentral-01.azurewebsites.net/api'//environment.apiUrl;
  private readonly apiUrl = environment.apiUrl;
  constructor(private http: HttpClient) {}

  validarQr(data: any): Observable<any> {
    console.log('Validando QR con los siguientes datos:', data);
      // Crea un objeto con los datos de inicio de sesión
      return this.http.post<any>(
        this.apiUrl+'/auth/validar',
        data
      );
    }
}
