import { ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgFor, NgIf } from '@angular/common';
import { Usuario, UsuarioService } from '../services/usuario';

@Component({ selector: 'app-usuarios', standalone: true, imports: [FormsModule, NgFor, NgIf], templateUrl: './usuarios.html' })
export class Usuarios implements OnInit {
  usuarios: Usuario[] = [];
  mostrarPassword = false;
  usuario: Usuario = this.nuevoUsuario();
  editando = false;
  constructor(private usuarioService: UsuarioService, private cdr: ChangeDetectorRef) { }
  ngOnInit(): void { this.listar(); }
  nuevoUsuario(): Usuario { return { nombre: '', email: '', contrasena: '', rol: 'ROLE_USER', activo: true }; }
  listar(): void { this.usuarioService.listar().subscribe({ next: data => { this.usuarios = data; this.cdr.detectChanges(); }, error: err => console.error(err) }); }
  guardar(): void { const req = this.editando && this.usuario.id ? this.usuarioService.actualizar(this.usuario.id, this.usuario) : this.usuarioService.crear(this.usuario); req.subscribe(() => { this.limpiar(); this.listar(); }); }
  editar(u: Usuario): void { this.usuario = { ...u, contrasena: '' }; this.editando = true; }
  eliminar(id?: number): void { if (!id || !confirm('¿Eliminar usuario?')) return; this.usuarioService.eliminar(id).subscribe(() => this.listar()); }
  limpiar(): void { this.usuario = this.nuevoUsuario(); this.editando = false; }
}
