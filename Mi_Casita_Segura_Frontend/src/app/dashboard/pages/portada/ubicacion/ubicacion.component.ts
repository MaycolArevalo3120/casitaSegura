import { Component, AfterViewInit } from '@angular/core';
import * as L from 'leaflet';
import { HeaderComponent } from '../../../../shared/header/header.component';
import { FooterComponent } from '../../../../shared/footer/footer.component';
import { tileLayer, latLng, marker, icon } from 'leaflet';

@Component({
  selector: 'app-ubicacion',
  standalone: true,
  imports: [FooterComponent,HeaderComponent],
  templateUrl: './ubicacion.component.html',
  styleUrls: ['./ubicacion.component.css']
})
export default class UbicacionComponent {
  options = {
    layers: [
      tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
        maxZoom: 18,
        attribution: '© OpenStreetMap'
      })
    ],
    zoom: 14,
    center: latLng(14.6393, -90.5975)
  };

  layers = [
    marker([14.6393, -90.5975], {
      icon: icon({
        iconSize: [25, 41],
        iconAnchor: [13, 41],
        iconUrl: 'https://unpkg.com/leaflet@1.7.1/dist/images/marker-icon.png',
        shadowUrl: 'https://unpkg.com/leaflet@1.7.1/dist/images/marker-shadow.png'
      })
    })
  ];
}
