import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { AuthService } from './auth';
export interface TipoHabitacion { id?: number; nombre: string; capacidad?: number; precioBase?: number; descripcion: string; serviciosIncluidos?: string; fotografia?: string; estado?: string; precioNoche?: number; }
@Injectable({ providedIn: 'root' })
export class TipoHabitacionService { private apiUrl = 'http://localhost:8080/api/tipos-habitacion'; constructor(private http: HttpClient, private auth: AuthService) { } listar(): Observable<TipoHabitacion[]> { return this.http.get<TipoHabitacion[]>(this.apiUrl, this.auth.getAuthOptions()); } crear(tipo: TipoHabitacion): Observable<TipoHabitacion> { return this.http.post<TipoHabitacion>(this.apiUrl, tipo, this.auth.getAuthOptions()); } actualizar(id: number, tipo: TipoHabitacion): Observable<TipoHabitacion> { return this.http.put<TipoHabitacion>(`${this.apiUrl}/${id}`, tipo, this.auth.getAuthOptions()); } eliminar(id: number): Observable<void> { return this.http.delete<void>(`${this.apiUrl}/${id}`, this.auth.getAuthOptions()); } }
