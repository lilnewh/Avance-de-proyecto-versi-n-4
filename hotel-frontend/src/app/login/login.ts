import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { NgIf } from '@angular/common';
import { AuthService } from '../services/auth';

@Component({ selector: 'app-login', standalone: true, imports: [FormsModule, NgIf], templateUrl: './login.html' })
export class Login {
  email = '';
  password = '';
  error = '';

  constructor(private authService: AuthService, private router: Router) { }

  ingresar(): void {
    this.error = '';
    this.authService.login(this.email, this.password).subscribe({
      next: (respuesta) => {
        if (!respuesta.token) {
          this.error = 'Credenciales incorrectas';
          return;
        }
        this.authService.guardarSesion(respuesta);
        this.router.navigate(['/habitaciones']);
      },
      error: () => this.error = 'Correo o contraseña incorrectos'
    });
  }
}
