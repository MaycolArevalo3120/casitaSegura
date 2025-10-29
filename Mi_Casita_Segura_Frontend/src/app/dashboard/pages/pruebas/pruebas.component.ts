import { Component, OnInit, ViewChild, ElementRef, OnDestroy, inject } from '@angular/core';
import { ZXingScannerModule } from '@zxing/ngx-scanner';
import { CommonModule } from '@angular/common';
import { BrowserMultiFormatReader, IScannerControls } from '@zxing/browser';
import { Result, NotFoundException, BarcodeFormat, DecodeHintType } from '@zxing/library';
import { QrService } from '../../../services/qr.service';

@Component({
  selector: 'app-pruebas',
  standalone: true,
  imports: [ZXingScannerModule, CommonModule],
  templateUrl: './pruebas.component.html',
  styleUrl: './pruebas.component.css'
})
export default class PruebasComponent implements OnInit, OnDestroy {
  @ViewChild('video1') video1!: ElementRef<HTMLVideoElement>;
  @ViewChild('video2') video2!: ElementRef<HTMLVideoElement>;

  qr1: string | null = null;
  qr2: string | null = null;
  timer1: number | null = null;
  timer2: number | null = null;

  private readonly qRService = inject(QrService);
  private scanner: BrowserMultiFormatReader;
  private controls1!: IScannerControls;
  private controls2!: IScannerControls;

  constructor() {
    const hints = new Map();
    hints.set(DecodeHintType.POSSIBLE_FORMATS, [BarcodeFormat.QR_CODE]);
    this.scanner = new BrowserMultiFormatReader(hints, { delayBetweenScanAttempts: 500 });
  }

  async ngOnInit(): Promise<void> {
    try {
      await navigator.mediaDevices.getUserMedia({ video: true });
      console.log('Permiso concedido para acceder a la cámara.');
    } catch (err) {
      console.error('Permiso denegado o error de cámara:', err);
      return;
    }

    const devices = await navigator.mediaDevices.enumerateDevices();
    const cameras = devices.filter(d => d.kind === 'videoinput');

    if (cameras.length < 2) {
      console.warn('Se necesita al menos dos cámaras.');
      return;
    }

    this.iniciarEscaneoQR1(cameras[0].deviceId);
    this.iniciarEscaneoQR2(cameras[1].deviceId);
  }

  private iniciarEscaneoQR1(deviceId: string) {
    this.startScanner(this.video1.nativeElement, deviceId, result => {
      this.qr1 = result.getText();
      console.log('QR 1:', this.qr1);
      const correo = localStorage.getItem('correo');
      const idUsuario = localStorage.getItem('idUsuario');

      this.qRService.validarQr({ valorQr: this.qr1, email: correo, esEntrada: true, idUsuario }).subscribe(
        (response) => {
          console.log('Respuesta del servidor:', response);
          this.controls1?.stop();

          this.timer1 = 5;
          const interval = setInterval(() => {
            this.timer1!--;
            if (this.timer1 === 0) {
              clearInterval(interval);
              this.qr1 = null;
              this.timer1 = null;
              this.iniciarEscaneoQR1(deviceId);
            }
          }, 1000);
        }
      );
    });
  }

  private iniciarEscaneoQR2(deviceId: string) {
    this.startScanner(this.video2.nativeElement, deviceId, result => {
      this.qr2 = result.getText();
      console.log('QR 2:', this.qr2);
      const correo = localStorage.getItem('correo');
      const idUsuario = localStorage.getItem('idUsuario');

      this.qRService.validarQr({ valorQr: this.qr2, email: correo, esEntrada: false, idUsuario }).subscribe(
        (response) => {
          console.log('Respuesta del servidor:', response);
          this.controls2?.stop();

          this.timer2 = 5;
          const interval = setInterval(() => {
            this.timer2!--;
            if (this.timer2 === 0) {
              clearInterval(interval);
              this.qr2 = null;
              this.timer2 = null;
              this.iniciarEscaneoQR2(deviceId);
            }
          }, 1000);
        }
      );
    });
  }

  private startScanner(
    videoElement: HTMLVideoElement,
    deviceId: string,
    onResult: (result: Result) => void
  ) {
    this.scanner.decodeFromVideoDevice(deviceId, videoElement, (result, error, controls) => {
      if (controls && !this.controls1 && videoElement === this.video1.nativeElement) {
        this.controls1 = controls;
      } else if (controls && !this.controls2 && videoElement === this.video2.nativeElement) {
        this.controls2 = controls;
      }

      if (result) {
        onResult(result);
      }

      if (error && !(error instanceof NotFoundException)) {
        console.warn('Error escaneando QR:', error);
      }
    });
  }

  ngOnDestroy(): void {
    this.controls1?.stop();
    this.controls2?.stop();
  }
}
