import { Component } from '@angular/core';
import { FooterComponent } from '../../../../shared/footer/footer.component';
import { HeaderComponent } from '../../../../shared/header/header.component';

@Component({
  selector: 'app-amenidades',
  standalone: true,
  imports: [FooterComponent, HeaderComponent],
  templateUrl: './amenidades.component.html',
  styleUrl: './amenidades.component.css'
})
export default class AmenidadesComponent {

}
