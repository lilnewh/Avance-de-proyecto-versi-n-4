import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { AuthService } from './auth';

export interface Habitacion { id?: number; numero: string; piso?: number; capacidad?: number; capacidadMaxima?: number; precioNoche?: number; descripcion?: string; disponible?: boolean; ocupada?: boolean; personasOcupando?: number; estado?: string; fechaEntradaActual?: string; fechaSalidaActual?: string; disponibleDesde?: string; tiempoLimpiezaMinutos?: number; tiempoRevisionMinutos?: number; observaciones?: string; tipoHabitacionId?: number | null; usuarioId?: number | null; }

@Injectable({ providedIn: 'root' })
export class HabitacionService {
  private apiUrl = 'http://localhost:8080/api/habitaciones';
  constructor(private http: HttpClient, private auth: AuthService) { }
  listar(): Observable<Habitacion[]> { return this.http.get<Habitacion[]>(this.apiUrl, this.auth.getAuthOptions()); }
  crear(habitacion: Habitacion): Observable<Habitacion> { return this.http.post<Habitacion>(this.apiUrl, habitacion, this.auth.getAuthOptions()); }
  actualizar(id: number, habitacion: Habitacion): Observable<Habitacion> { return this.http.put<Habitacion>(`${this.apiUrl}/${id}`, habitacion, this.auth.getAuthOptions()); }
  actualizarRecepcion(id: number, habitacion: Partial<Habitacion>): Observable<Habitacion> { return this.http.patch<Habitacion>(`${this.apiUrl}/${id}/recepcion`, habitacion, this.auth.getAuthOptions()); }
  cambiarEstado(id: number, estado: string): Observable<Habitacion> { return this.http.patch<Habitacion>(`${this.apiUrl}/${id}/estado?estado=${estado}`, {}, this.auth.getAuthOptions()); }
  agendar(id: number, personasOcupando: number): Observable<Habitacion> { return this.http.patch<Habitacion>(`${this.apiUrl}/${id}/agendar`, { personasOcupando }, this.auth.getAuthOptions()); }
  eliminar(id: number): Observable<void> { return this.http.delete<void>(`${this.apiUrl}/${id}`, this.auth.getAuthOptions()); }
}
