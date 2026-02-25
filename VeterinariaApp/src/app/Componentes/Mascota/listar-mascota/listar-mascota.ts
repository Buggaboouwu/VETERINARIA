import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { ServiceWs } from '../../../Service/service-ws';
import { CommonModule } from '@angular/common';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-listar-mascota',
  imports: [CommonModule],
  templateUrl: './listar-mascota.html',
  styleUrl: './listar-mascota.css'
})
export class ListarMascota implements OnInit {

  mascotas: any[] = [];

  constructor(private service: ServiceWs, private router: Router) {}

  ngOnInit(): void {
    this.cargar();
  }

  cargar(): void {
    this.service.listarMascotas().subscribe(data => {
      this.mascotas = data;
    });
  }

  eliminar(id: number): void {
    Swal.fire({
      title: '¿Estás seguro?',
      text: 'No podrás revertir esto',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: 'rgb(248, 161, 161)',
      cancelButtonColor: '#99ceff',
      confirmButtonText: 'Sí, eliminar',
      cancelButtonText: 'Cancelar'
    }).then(result => {
      if (result.isConfirmed) {
        this.service.eliminarMascota(id).subscribe(() => {
          Swal.fire(' eliminada');
          this.cargar();
        });
      }
    });
  }

  editar(id: number): void {
    this.router.navigate(['/editarMascota', id]);
  }

  guardar(): void {
    this.router.navigate(['/guardarMascota']);
  }
}