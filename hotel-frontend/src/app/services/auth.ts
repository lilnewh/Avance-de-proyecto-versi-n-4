import { Injectable, PLATFORM_ID, inject } from '@angular/core';
import { isPlatformBrowser } from '@angular/common';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface LoginResponse { token?: string; tipo?: string; id?: number; nombre?: string; email?: string; rol?: string; }

@Injectable({ providedIn: 'root' })
export class AuthService {
  private apiUrl = 'http://localhost:8080/api/auth';
  private platformId = inject(PLATFORM_ID);
  constructor(private http: HttpClient) { }
  private esNavegador(): boolean { return isPlatformBrowser(this.platformId); }
  login(email: string, contrasena: string): Observable<LoginResponse> { return this.http.post<LoginResponse>(`${this.apiUrl}/login`, { email, contrasena }); }
  registrar(usuario: any): Observable<any> { return this.http.post<any>(`${this.apiUrl}/register`, usuario); }
  guardarSesion(usuario: LoginResponse): void { if (!this.esNavegador()) return; localStorage.setItem('token', usuario.token || ''); localStorage.setItem('rol', usuario.rol || ''); localStorage.setItem('nombre', usuario.nombre || ''); localStorage.setItem('email', usuario.email || ''); localStorage.setItem('id', String(usuario.id || '')); }
  getAuthOptions() { const token = this.esNavegador() ? localStorage.getItem('token') : ''; return { headers: new HttpHeaders({ Authorization: `Bearer ${token}` }) }; }
  logout(): void { if (!this.esNavegador()) return; localStorage.clear(); }
  estaLogueado(): boolean { return this.esNavegador() && !!localStorage.getItem('token'); }
  obtenerRol(): string { return this.esNavegador() ? (localStorage.getItem('rol') || '') : ''; }
  obtenerNombre(): string { return this.esNavegador() ? (localStorage.getItem('nombre') || '') : ''; }
  esAdmin(): boolean { return this.obtenerRol() === 'ROLE_ADMIN'; }
  esRecepcionista(): boolean { return this.obtenerRol() === 'ROLE_RECEPCIONISTA'; }
  esUsuario(): boolean { return this.obtenerRol() === 'ROLE_USER' || this.obtenerRol() === 'ROLE_CLIENTE'; }
  esLimpieza(): boolean { return this.obtenerRol() === 'ROLE_LIMPIEZA'; }
  esSeguridad(): boolean { return this.obtenerRol() === 'ROLE_SEGURIDAD'; }
  esRestaurante(): boolean { return this.obtenerRol() === 'ROLE_RESTAURANTE'; }
}
