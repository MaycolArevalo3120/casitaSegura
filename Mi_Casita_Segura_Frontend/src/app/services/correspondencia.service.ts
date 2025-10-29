import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import {CorrespondenciaDTO} from "../interfaces/CorrespondenciaDTO";
import {environment} from "../../environments/environment";

@Injectable({ providedIn: 'root' })
export class CorrespondenciaService {
  //private readonly apiUrl = 'https://micasitaseguraback-dqfufpbdg3fjasds.canadacentral-01.azurewebsites.net/api'//environment.apiUrl;
  private readonly apiUrl = environment.apiUrl;

  constructor(private http: HttpClient) {}

  buscarUsuario(parametros: { correo?: string; dpi?: string; telefono?: string }): Observable<any> {
    let params = new HttpParams();
    if (parametros.correo) params = params.set('correo', parametros.correo);
    if (parametros.dpi) params = params.set('dpi', parametros.dpi);
    if (parametros.telefono) params = params.set('telefono', parametros.telefono);
    return this.http.get(`${this.apiUrl}/auth/buscar`, { params });
  }

  registrarCorrespondencia(dto: CorrespondenciaDTO): Observable<any> {
    return this.http.post(`${this.apiUrl}/correspondencia/registrar`, dto);
  }
}
