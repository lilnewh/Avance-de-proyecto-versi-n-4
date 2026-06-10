import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { AuthService } from './auth';
export interface Usuario { id?: number; nombre: string; apellido?: string; documentoIdentidad?: string; email: string; telefono?: string; direccion?: string; contrasena?: string; rol: string; estado?: string; activo?: boolean; }
@Injectable({ providedIn: 'root' })
export class UsuarioService { private apiUrl = 'http://localhost:8080/api/usuarios'; constructor(private http: HttpClient, private auth: AuthService) { } listar(): Observable<Usuario[]> { return this.http.get<Usuario[]>(this.apiUrl, this.auth.getAuthOptions()); } crear(usuario: Usuario): Observable<Usuario> { return this.http.post<Usuario>(this.apiUrl, usuario, this.auth.getAuthOptions()); } actualizar(id: number, usuario: Usuario): Observable<Usuario> { return this.http.put<Usuario>(`${this.apiUrl}/${id}`, usuario, this.auth.getAuthOptions()); } eliminar(id: number): Observable<void> { return this.http.delete<void>(`${this.apiUrl}/${id}`, this.auth.getAuthOptions()); } }
