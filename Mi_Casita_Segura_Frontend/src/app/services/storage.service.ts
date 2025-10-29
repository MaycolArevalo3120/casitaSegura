import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Injectable({ providedIn: 'root' })
export class StorageService {
  constructor(private http: HttpClient) {}
  isBrowser: boolean = typeof window !== 'undefined';

  getItem(key: string): string | null {
    return this.isBrowser ? localStorage.getItem(key) : null;
  }

  getRol() {
    return this.isBrowser ? localStorage.getItem("rol") : null;
  }

  getNombre() {
    return this.isBrowser ? localStorage.getItem("nombre") : null;
  }

  getCorreo() {
    return this.isBrowser ? localStorage.getItem("correo") : null;
  }

  setItem(key: string, value: string): void {
    if (this.isBrowser) {
      localStorage.setItem(key, value);
    }
  }

  removeItem(key: string): void {
    if (this.isBrowser) {
      localStorage.removeItem(key);
    }
  }


}
