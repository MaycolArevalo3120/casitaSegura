import {Component, ElementRef, ViewChild, AfterViewInit, ChangeDetectorRef} from '@angular/core';
import Chart from 'chart.js/auto';
import { MovimientosService } from '../../../services/movimientos.service';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import * as XLSX from 'xlsx';
import * as FileSaver from 'file-saver';
import jsPDF from 'jspdf';
import html2canvas from 'html2canvas';


@Component({
  selector: 'app-grafica-movimientos',
  standalone: true,
  imports: [CommonModule,FormsModule],
  templateUrl: './grafica-movimientos.component.html',
})
export default class GraficaMovimientosComponent implements AfterViewInit {
  @ViewChild('chartCanvas') chartCanvas!: ElementRef<HTMLCanvasElement>;
  fechaSeleccionada = '';
  resumenData: { fecha: string; ingresos: number; egresos: number }[] = [];

  chart: Chart | undefined;

  constructor(private movimientosService: MovimientosService, private cdr: ChangeDetectorRef) {}

  ngAfterViewInit() {}

  buscar() {
    if (!this.fechaSeleccionada) return;

    this.movimientosService.obtenerResumenPorFecha(this.fechaSeleccionada).subscribe(data => {
      if (data.length > 0) {
        const resumen = data[0];

        const ingresos = resumen.ingresos;
        const egresos = resumen.egresos;

        if (this.chart) {
          this.chart.destroy(); // destruir gráfico anterior
        }

        this.chart = new Chart(this.chartCanvas.nativeElement, {
          type: 'bar',
          data: {
            labels: ['Ingresos', 'Egresos'],
            datasets: [{
              label: `Movimientos del ${resumen.fecha}`,
              data: [ingresos, egresos],
              backgroundColor: ['#3b82f6', '#ef4444'],
              borderRadius: 8,
            }]
          },
          options: {
            responsive: true,
            plugins: {
              legend: { display: false },
              title: {
                display: true,
                text: 'Resumen de Movimientos'
              }
            }
          }
        });
      }
    });
  }

  fechaInicio = '';
  fechaFin = '';

  buscarRango() {
    if (!this.fechaInicio || !this.fechaFin) return;

    this.movimientosService.obtenerResumenIngresosEgresos(this.fechaInicio, this.fechaFin).subscribe(data => {
      this.resumenData = data;
      if (this.chart) {
        this.chart.destroy();
      }

      const labels = data.map(d => d.fecha);
      const ingresos = data.map(d => d.ingresos);
      const egresos = data.map(d => d.egresos);

      this.chart = new Chart(this.chartCanvas.nativeElement, {
        type: 'bar',
        data: {
          labels: labels,
          datasets: [
            {
              label: 'Ingresos',
              data: ingresos,
              backgroundColor: '#3b82f6',
              borderRadius: 8,
            },
            {
              label: 'Egresos',
              data: egresos,
              backgroundColor: '#ef4444',
              borderRadius: 8,
            }
          ]
        },
        options: {
          responsive: true,
          plugins: {
            title: {
              display: true,
              text: 'Ingresos y Egresos por Día'
            }
          }
        }
      });this.cdr.detectChanges();
    });
  }
  exportarExcel(data: any[]) {
    const worksheet = XLSX.utils.json_to_sheet(data);
    const workbook = { Sheets: { 'Movimientos': worksheet }, SheetNames: ['Movimientos'] };
    const excelBuffer = XLSX.write(workbook, { bookType: 'xlsx', type: 'array' });

    const blob = new Blob([excelBuffer], { type: 'application/octet-stream' });
    FileSaver.saveAs(blob, 'resumen_movimientos.xlsx');
  }

  exportarPDF() {
    const content = document.getElementById('contenedorExportable');
    if (!content) return;

    html2canvas(content).then(canvas => {
      const imgData = canvas.toDataURL('image/png');
      const pdf = new jsPDF('landscape', 'mm', 'a4');
      const imgProps = pdf.getImageProperties(imgData);
      const pdfWidth = pdf.internal.pageSize.getWidth();
      const pdfHeight = (imgProps.height * pdfWidth) / imgProps.width;

      pdf.addImage(imgData, 'PNG', 0, 10, pdfWidth, pdfHeight);
      pdf.save('reporte_movimientos.pdf');
    });
  }

}
