import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { ServiceWs } from '../../../Service/service-ws';
import { CommonModule } from '@angular/common';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-listar-responsable',
  imports: [CommonModule],
  templateUrl: './listar-responsable.html',
  styleUrl: './listar-responsable.css'
})
export class ListarResponsable implements OnInit {

  responsables: any[] = [];

  constructor(private service: ServiceWs, private router: Router) {}

  ngOnInit(): void {
    this.cargar();
  }

  cargar(): void {
    this.service.listarResponsables().subscribe(data => {
      this.responsables = data;
    });
  }

  eliminar(id: number): void {
    Swal.fire({
      title: '¿Estás seguro?',
      text: 'No podrás revertir esto',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: 'rgb(250, 149, 149)',
      cancelButtonColor: '#9dcfff',
      confirmButtonText: 'Sí, eliminar',
      cancelButtonText: 'Cancelar'
    }).then(result => {
      if (result.isConfirmed) {
        this.service.eliminarResponsable(id).subscribe(() => {
          Swal.fire('Eliminado');
          this.cargar();
        });
      }
    });
  }

  editar(id: number): void {
    this.router.navigate(['/editarResponsable', id]);
  }

  guardar(): void {
    this.router.navigate(['/guardarResponsable']);
  }
}