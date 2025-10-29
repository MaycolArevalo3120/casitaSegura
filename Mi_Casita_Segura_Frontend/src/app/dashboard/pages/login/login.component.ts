import { Component, OnInit, inject,PLATFORM_ID, Inject  } from '@angular/core';
import {
  FormBuilder,
  FormGroup,
  ReactiveFormsModule,
  Validators,
} from '@angular/forms';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { LoginService } from '../../../services/login.service';
import { isPlatformBrowser } from '@angular/common';
import { HttpErrorResponse } from '@angular/common/http';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './login.component.html',
  styleUrl: './login.component.css',
})
export default class LoginComponent implements OnInit {
  loginForm: FormGroup;

  private readonly authService = inject(LoginService);

  constructor(private fb: FormBuilder, private router: Router,@Inject(PLATFORM_ID) private platformId: Object) {
    this.loginForm = this.fb.group({
      email: ['', [Validators.required, Validators.email]],
      password: ['', Validators.required],
    });
  }

  ngOnInit(): void {
    if (isPlatformBrowser(this.platformId)) {
      localStorage.removeItem('jwt');
      localStorage.removeItem('rol');
      localStorage.removeItem('nombre');
      localStorage.removeItem('correo');
      localStorage.removeItem('idUsuario');
    }
  }

  onSubmit(event: Event) {
    event.preventDefault();

    if (this.loginForm.valid) {
      this.authService.login(this.loginForm.value).subscribe(
        (response) => {
          localStorage.setItem('jwt', response.accessToken);
          localStorage.setItem('rol', response.role);
          localStorage.setItem('nombre', response.username);
          localStorage.setItem('idUsuario', response.idUsuario);
          localStorage.setItem('correo', this.loginForm.get('email')!.value);
          this.router.navigate(['/dashboard']);
        },
        (error: HttpErrorResponse) => {
          if (error.status==401) {
            Swal.fire({
              icon: "error",
              title: "Oops...",
              text: error.error
            }); 
          }else{
            console.error('Error en la solicitud:',  error.error);
          }
        }
      );
    } else {
      this.loginForm.markAllAsTouched();
    }
  }
}
