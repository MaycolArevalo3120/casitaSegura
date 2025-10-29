import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { BehaviorSubject, Observable,map } from 'rxjs';
import { environment } from '../../environments/environment';
@Injectable({
  providedIn: 'root'
})
export class LoginService {

  //private readonly apiUrl = 'https://micasitaseguraback-dqfufpbdg3fjasds.canadacentral-01.azurewebsites.net/api'//environment.apiUrl;
  private readonly apiUrl = environment.apiUrl;
  private readonly isAuthenticatedSubject = new BehaviorSubject<boolean>(false);
  constructor(private http: HttpClient) {

  }
  ngOnInit(): void {
    localStorage.removeItem('jwt');
    localStorage.removeItem('rol');
    localStorage.removeItem('nombre');
    localStorage.removeItem('correo');
  }

  login(data: any): Observable<any> {
    // Crea un objeto con los datos de inicio de sesión
    return this.http.post<any>(
      this.apiUrl+'/auth/login',
      data
    );
  }
  loginBackEnd(credentials: any) {
    return this.http.post<any>(`${this.apiUrl}/auth/login`, credentials)
      .pipe(
        map(response => {
          this.isAuthenticatedSubject.next(true);
          return response;
        })
      );
  }
}
