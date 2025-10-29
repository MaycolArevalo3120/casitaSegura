import { ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { ChatService } from '../../../services/chat.service';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { environment } from '../../../../environments/environment';

@Component({
  selector: 'app-chat',
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: './chat.component.html',
  styleUrl: './chat.component.css'
})
export default class ChatComponent implements OnInit {
  //private readonly apiUrl = 'https://micasitaseguraback-dqfufpbdg3fjasds.canadacentral-01.azurewebsites.net/api'//environment.apiUrl;
  private readonly apiUrl = environment.apiUrl;
  guardias: string[] = []; // puede ser guardias conectados o usuarios que le han escrito al guardia
  mensajes: { from: string, mensaje: string }[] = [];
  mensaje = '';
  usuarioDestino = '';
  usuarioActual = '';
  rolUsuario = '';

  constructor(
    private chatService: ChatService,
    private http: HttpClient,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    const token = localStorage.getItem('jwt')!;
    const payload = JSON.parse(atob(token.split('.')[1]));
    this.usuarioActual = payload.sub;
    this.rolUsuario = payload.rol;

    this.chatService.connect(token);

    this.chatService.onMessage((msg) => {
      console.log('🟢 Mensaje entrante:', msg);

      // Si el guardia recibe un mensaje nuevo de otro usuario, cambia el destino
      if (this.rolUsuario === 'GUARDIA_EMERGENCIAS' && msg.from !== this.usuarioDestino) {
        this.usuarioDestino = msg.from;
        this.cargarHistorial();
      }

      this.mensajes.push(msg);
      this.scrollAlFinal();
      this.cdr.detectChanges();
    });

    // Si es usuario normal, carga los guardias conectados
    if (this.rolUsuario === 'USER') {
      this.http.get<string[]>(`${this.apiUrl}/chat/guardias-conectados`)
        .subscribe({
          next: (data) => {
            this.guardias = [...data];
            this.cdr.detectChanges();
          },
          error: (err) => {
            console.error('Error al obtener guardias conectados:', err);
            this.cdr.detectChanges();
          }
        });
    }

    // Si es guardia, carga usuarios que le han escrito
    if (this.rolUsuario === 'GUARDIA_EMERGENCIAS') {
      this.http.get<string[]>(`${this.apiUrl}/chat/usuarios-que-me-han-escrito?guardia=${this.usuarioActual}`)
        .subscribe({
          next: (data) => {
            console.log('🟢 Usuarios que han escrito al guardia:', data);
            this.guardias = [...data];
            this.cdr.detectChanges();
          },
          error: (err) => {
            console.error('❌ Error al obtener conversaciones del guardia:', err);
            this.cdr.detectChanges();
          }
        });
    }
  }

  enviarMensaje(): void {
    if (this.usuarioDestino && this.mensaje.trim()) {
      this.chatService.send(this.usuarioDestino, this.mensaje);
      this.mensajes.push({ from: this.usuarioActual, mensaje: this.mensaje });
      this.scrollAlFinal();
      this.mensaje = '';
    }
  }

  onSeleccionGuardia(): void {
    this.cargarHistorial();
  }

  onSeleccionUsuarioEscritor(usuario: string): void {
    this.usuarioDestino = usuario;
    this.cargarHistorial();
    this.cdr.detectChanges();
  }

  cargarHistorial(): void {
    if (this.usuarioDestino && this.usuarioActual) {
      this.chatService.obtenerHistorial(this.usuarioActual, this.usuarioDestino)
        .subscribe((data) => {
          this.mensajes = [...data];
          this.scrollAlFinal();
          this.cdr.detectChanges();
        });
    }
  }

  private scrollAlFinal(): void {
    setTimeout(() => {
      const mensajesDiv = document.getElementById('chat-mensajes');
      mensajesDiv?.scrollTo({ top: mensajesDiv.scrollHeight, behavior: 'smooth' });
    }, 50);
  }
}
