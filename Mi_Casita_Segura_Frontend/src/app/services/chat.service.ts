import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class ChatService {
  private ws!: WebSocket;
  constructor(private http: HttpClient) {}

  connect(token: string): void {
    //this.ws = new WebSocket(`ws://localhost:8080/ws/chat?token=${token}`);
    this.ws = new WebSocket(`wss://micasitaseguraback-dqfufpbdg3fjasds.canadacentral-01.azurewebsites.net/ws/chat?token=${token}`);
    

    this.ws.onopen = () => console.log('🔗 Conectado al WebSocket');
    this.ws.onclose = () => console.log('❌ WebSocket cerrado');
  }

  send(to: string, mensaje: string): void {
    if (this.ws?.readyState === WebSocket.OPEN) {
      this.ws.send(JSON.stringify({ to, mensaje }));
    }
  }

  onMessage(callback: (msg: { from: string, mensaje: string }) => void): void {
    this.ws.onmessage = (event) => {
      const data = JSON.parse(event.data);
      callback(data);
    };
  }
  obtenerHistorial(usuario1: string, usuario2: string) {
    return this.http.get<{ from: string, mensaje: string }[]>(
      `https://micasitaseguraback-dqfufpbdg3fjasds.canadacentral-01.azurewebsites.net/api/chat/historial?usuario1=${usuario1}&usuario2=${usuario2}`
    );
  }
}
