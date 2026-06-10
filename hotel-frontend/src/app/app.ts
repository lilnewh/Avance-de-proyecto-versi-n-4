import { Component } from '@angular/core';
import { Router, RouterLink, RouterOutlet } from '@angular/router';
import { NgIf } from '@angular/common';
import { AuthService } from './services/auth';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, RouterLink, NgIf],
  templateUrl: './app.html'
})
export class App {

  constructor(
    public authService: AuthService,
    private router: Router
  ) { }

  cerrarSesion(): void {
    this.authService.logout();
    this.router.navigate(['/login']);
  }
}