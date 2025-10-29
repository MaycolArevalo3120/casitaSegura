import { Component } from '@angular/core';
import { FooterComponent } from '../../../../shared/footer/footer.component';
import { HeaderComponent } from '../../../../shared/header/header.component';

@Component({
  selector: 'app-inmobiliaria',
  standalone: true,
  imports: [HeaderComponent,FooterComponent],
  templateUrl: './inmobiliaria.component.html',
  styleUrl: './inmobiliaria.component.css'
})
export default class InmobiliariaComponent {

}
