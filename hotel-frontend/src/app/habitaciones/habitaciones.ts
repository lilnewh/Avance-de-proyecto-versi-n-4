import { ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgFor, NgIf } from '@angular/common';
import { Habitacion, HabitacionService } from '../services/habitacion';
import { AuthService } from '../services/auth';

@Component({ selector: 'app-habitaciones', standalone: true, imports: [FormsModule, NgFor, NgIf], templateUrl: './habitaciones.html' })
export class Habitaciones implements OnInit {
  habitaciones: Habitacion[] = [];
  mensaje = '';
  error = '';
  habitacion: Habitacion = this.nuevaHabitacion();
  editando = false;

  constructor(private habitacionService: HabitacionService, public authService: AuthService, private cdr: ChangeDetectorRef) { }
  ngOnInit(): void { this.listar(); }

  nuevaHabitacion(): Habitacion { return { numero: '', piso: 1, capacidad: 1, disponible: true, ocupada: false, personasOcupando: 0, tipoHabitacionId: null, usuarioId: null }; }

  listar(): void {
    this.habitacionService.listar().subscribe({
      next: data => { this.habitaciones = data; this.cdr.detectChanges(); },
      error: () => this.error = 'No se pudieron cargar las habitaciones. Verifica que el backend esté activo y el token sea válido.'
    });
  }

  guardar(): void {
    this.mensaje = ''; this.error = '';
    const accion = this.editando && this.habitacion.id
      ? this.habitacionService.actualizar(this.habitacion.id, this.habitacion)
      : this.habitacionService.crear(this.habitacion);
    accion.subscribe({ next: () => { this.mensaje = 'Habitación guardada correctamente'; this.limpiar(); this.listar(); }, error: () => this.error = 'No tienes permiso o hay datos inválidos.' });
  }

  guardarRecepcion(h: Habitacion): void {
    this.habitacionService.actualizarRecepcion(h.id!, { ocupada: h.ocupada, personasOcupando: h.personasOcupando || 0 }).subscribe({
      next: () => { this.mensaje = 'Estado actualizado por recepción'; this.listar(); },
      error: () => this.error = 'No se pudo actualizar el estado de la habitación.'
    });
  }

  agendar(h: Habitacion): void {
    const personas = h.personasOcupando && h.personasOcupando > 0 ? h.personasOcupando : 1;
    this.habitacionService.agendar(h.id!, personas).subscribe({
      next: () => { this.mensaje = 'Habitación agendada correctamente'; this.listar(); },
      error: () => this.error = 'No se pudo agendar. Puede estar ocupada o superar la capacidad.'
    });
  }

  editar(h: Habitacion): void { this.habitacion = { ...h }; this.editando = true; }
  eliminar(id?: number): void { if (!id || !confirm('¿Eliminar habitación?')) return; this.habitacionService.eliminar(id).subscribe(() => this.listar()); }
  limpiar(): void { this.habitacion = this.nuevaHabitacion(); this.editando = false; }
}
