import { Routes } from '@angular/router';
import { Login } from './login/login';
import { Habitaciones } from './habitaciones/habitaciones';
import { Usuarios } from './usuarios/usuarios';
import { TipoHabitacionComponent } from './tipo-habitacion/tipo-habitacion';
import { Operaciones } from './operaciones/operaciones';

export const routes: Routes = [
  { path: '', redirectTo: 'login', pathMatch: 'full' },
  { path: 'login', component: Login },
  { path: 'habitaciones', component: Habitaciones },
  { path: 'usuarios', component: Usuarios },
  { path: 'tipo-habitacion', component: TipoHabitacionComponent },
  { path: 'reservas', component: Operaciones, data: { modulo: 'reservas', titulo: 'Reservas' } },
  { path: 'limpieza', component: Operaciones, data: { modulo: 'limpieza', titulo: 'Limpieza' } },
  { path: 'seguridad', component: Operaciones, data: { modulo: 'seguridad', titulo: 'Seguridad' } },
  { path: 'restaurante', component: Operaciones, data: { modulo: 'restaurante', titulo: 'Restaurante' } },
  { path: 'reportes', component: Operaciones, data: { modulo: 'reportes', titulo: 'Reportes' } },
];
