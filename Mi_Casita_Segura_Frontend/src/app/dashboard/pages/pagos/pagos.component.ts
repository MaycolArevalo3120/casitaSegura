// pagos.component.ts
import { ChangeDetectorRef, Component, OnInit, AfterViewChecked } from '@angular/core';
import { PagosService } from '../../../services/pagos.service';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { cp } from 'fs';
import Swal from 'sweetalert2';

declare const paypal: any; // <- para evitar error con el SDK de PayPal

@Component({
  selector: 'app-pagos',
  standalone: true,
  templateUrl: './pagos.component.html',
   imports: [
    CommonModule,
    FormsModule,
  ],
})


export default class PagosComponent implements OnInit, AfterViewChecked  {
  cobros: any[] = [];
  idResidencia!: number;
  paypalRendered = false;

  constructor(private pagosService: PagosService, private cdr: ChangeDetectorRef) {}

  ngOnInit(): void {
    this.idResidencia = this.obtenerIdResidenciaDesdeToken();
    this.cargarCobros();
  }

  ngAfterViewChecked(): void {
    // Renderiza PayPal solo si hay cobros seleccionados y no se ha renderizado aún
    const alMenosUnoSeleccionado = this.cobros.some(c => c.seleccionado);
    if (alMenosUnoSeleccionado && !this.paypalRendered) {
      this.renderizarPaypal();
      this.paypalRendered = true;
    }
    if (!alMenosUnoSeleccionado && this.paypalRendered) {
      const container = document.getElementById('paypal-button-container');
      if (container) container.innerHTML = '';
      this.paypalRendered = false;
    }
  }

  renderizarPaypal() {
    const total = this.calcularTotal();
    if (!document.getElementById('paypal-button-container')) return;

    paypal.Buttons({
      createOrder: (data: any, actions: any) => {
        return actions.order.create({
          purchase_units: [{
            amount: {
              value: total.toFixed(2),
              currency_code: 'CAD'
            }
          }]
        });
      },
      onApprove: (data: any, actions: any) => {
        return actions.order.capture().then((details: any) => {
          Swal.fire('Pago aprobado', `Pago completado por ${details.payer.name.given_name}`, 'success');
          this.pagarSeleccionados(); // Ejecuta el flujo normal
        });
      }
    }).render('#paypal-button-container');
  }

  calcularTotal(): number {
    return this.cobros
      .filter(c => c.seleccionado)
      .reduce((acc, c) => acc + c.montoCobro, 0);
  }

  pagarSeleccionados() {
    const idsCobros = this.cobros.filter(c => c.seleccionado).map(c => c.idCobro);
    const idUsuario = this.obtenerIdUsuarioDesdeToken();

    const payload = {
      idsCobros,
      idUsuario,
      idMetodoPago: 1
    };

    this.pagosService.pagarCobros(payload).subscribe({
      next: (response: string) => {
        Swal.fire('Éxito', response, 'success');
        this.cargarCobros();
        this.paypalRendered = false;
      },
      error: (err) => {
        console.error(err);
        Swal.fire('Error', 'No se pudo registrar el pago.\n' + err.error, 'error');
      }
    });
  }

  cargarCobros() {
    this.pagosService.listarCobrosPendientesPorResidencia(this.idResidencia).subscribe(data => {
      this.cobros = data.map(c => ({ ...c, seleccionado: false }));
      this.cdr.detectChanges();
    });
  }

  obtenerIdResidenciaDesdeToken(): number {
    const token = localStorage.getItem('jwt');
    const decoded = token ? JSON.parse(atob(token.split('.')[1])) : {};
    return decoded.idResidencia;
  }

  obtenerIdUsuarioDesdeToken(): number {
    const token = localStorage.getItem('jwt');
    const decoded = token ? JSON.parse(atob(token.split('.')[1])) : {};
    return decoded.idUsuario;
  }
  tieneCobrosSeleccionados(): boolean {
  return this.cobros.some(c => c.seleccionado);
}

}
