import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';
import QRCode from 'qrcode';

@Component({
  selector: 'app-tabla-visitantes',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './tabla-visitantes.component.html'
})
export class TablaVisitantesComponent {
  @Input() visitantes: any[] = [];

  qrsGenerados: { [idUsuario: number]: string } = {};
  visible: { [idUsuario: number]: boolean } = {};

  async generarQR(visitante: any) {
  const texto = visitante.qr || visitante.codigoQR;
    console.log('El visitante  código QR válido:', visitante,this.visitantes);

  if (!texto || texto.trim() === '') {
    console.warn('El visitante no tiene código QR válido:', visitante,this.visitantes);
    return;
  }

  try {
    const qrData = await QRCode.toDataURL(texto);
    this.qrsGenerados[visitante.idUsuario] = qrData;
    this.visible[visitante.idUsuario] = true;
  } catch (error) {
    console.error('Error generando QR:', error);
  }
}


  ocultarQR(idUsuario: number) {
    this.visible[idUsuario] = false;
  }
}
