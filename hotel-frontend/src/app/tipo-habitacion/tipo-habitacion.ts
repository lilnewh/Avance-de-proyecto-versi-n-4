import { ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgFor } from '@angular/common';
import { TipoHabitacion, TipoHabitacionService } from '../services/tipo-habitacion';

@Component({
  selector: 'app-tipo-habitacion',
  standalone: true,
  imports: [FormsModule, NgFor],
  templateUrl: './tipo-habitacion.html'
})
export class TipoHabitacionComponent implements OnInit {

  tiposHabitacion: TipoHabitacion[] = [];

  tipoHabitacion: TipoHabitacion = {
    nombre: '',
    descripcion: '',
    precioNoche: 0
  };

  editando = false;

  constructor(
    private tipoHabitacionService: TipoHabitacionService,
    private cdr: ChangeDetectorRef
  ) { }

  ngOnInit(): void {
    this.listar();
  }

  listar(): void {
    this.tipoHabitacionService.listar().subscribe({
      next: (data) => {
        console.log('Tipos recibidos:', data);
        this.tiposHabitacion = data;
        this.cdr.detectChanges();
      },
      error: (error) => {
        console.error('Error al cargar tipos de habitación:', error);
      }
    });
  }

  guardar(): void {
    if (this.editando && this.tipoHabitacion.id) {
      this.tipoHabitacionService.actualizar(this.tipoHabitacion.id, this.tipoHabitacion).subscribe(() => {
        this.limpiar();
        this.listar();
      });
    } else {
      this.tipoHabitacionService.crear(this.tipoHabitacion).subscribe(() => {
        this.limpiar();
        this.listar();
      });
    }
  }

  editar(tipo: TipoHabitacion): void {
    this.tipoHabitacion = { ...tipo };
    this.editando = true;
  }

  eliminar(id?: number): void {
    if (!id) return;

    this.tipoHabitacionService.eliminar(id).subscribe(() => {
      this.listar();
    });
  }

  limpiar(): void {
    this.tipoHabitacion = {
      nombre: '',
      descripcion: '',
      precioNoche: 0
    };
    this.editando = false;
  }
}

//export { TipoHabitacionComponent };