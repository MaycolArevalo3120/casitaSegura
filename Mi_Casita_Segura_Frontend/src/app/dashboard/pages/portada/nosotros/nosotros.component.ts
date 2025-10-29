import { Component } from '@angular/core';
import { FooterComponent } from '../../../../shared/footer/footer.component';
import { HeaderComponent } from '../../../../shared/header/header.component';

@Component({
  selector: 'app-nosotros',
  standalone: true,
  imports: [HeaderComponent,FooterComponent],
  templateUrl: './nosotros.component.html',
  styleUrl: './nosotros.component.css'
})
export default class NosotrosComponent {

}
