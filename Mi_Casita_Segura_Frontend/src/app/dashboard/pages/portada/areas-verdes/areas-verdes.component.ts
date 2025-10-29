import { Component } from '@angular/core';
import { FooterComponent } from '../../../../shared/footer/footer.component';
import { HeaderComponent } from '../../../../shared/header/header.component';

@Component({
  selector: 'app-areas-verdes',
  standalone: true,
  imports: [FooterComponent,HeaderComponent],
  templateUrl: './areas-verdes.component.html',
  styleUrl: './areas-verdes.component.css'
})
export default class AreasVerdesComponent {

}
