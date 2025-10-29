// catalogos.service.ts
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import {environment} from "../../environments/environment";

@Injectable({ providedIn: 'root' })
export class CatalogosService {
  //private readonly apiUrl = 'https://micasitaseguraback-dqfufpbdg3fjasds.canadacentral-01.azurewebsites.net/api'//environment.apiUrl;
  private readonly apiUrl = environment.apiUrl;

  constructor(private http: HttpClient) {}

  getDetallePorCatalogo(idCatalogo: number) {
    return this.http.get<any[]>(`${this.apiUrl}/catalogos/detalle/${idCatalogo}`);
  }
}
