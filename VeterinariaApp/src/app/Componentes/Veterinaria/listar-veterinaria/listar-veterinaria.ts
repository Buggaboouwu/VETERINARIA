import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { ServiceWs } from '../../../Service/service-ws';
import { CommonModule } from '@angular/common';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-listar-veterinaria',
  imports: [CommonModule],
  templateUrl: './listar-veterinaria.html',
  styleUrl: './listar-veterinaria.css'
})
export class ListarVeterinaria implements OnInit {

  veterinarias: any[] = [];

  constructor(private service: ServiceWs, private router: Router) {}

  ngOnInit(): void {
    this.cargar();
  }

  cargar(): void {
    this.service.listarVeterinarias().subscribe(data => {
      this.veterinarias = data;
    });
  }

  eliminar(id: number): void {
    Swal.fire({
      title: '¿Estás seguro?',
      text: 'No podrás revertir esto',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: 'rgb(255, 186, 186)',
      cancelButtonColor: '#a6d4ff',
      confirmButtonText: 'Sí, eliminar',
      cancelButtonText: 'Cancelar'
    }).then(result => {
      if (result.isConfirmed) {
        this.service.eliminarVeterinaria(id).subscribe(() => {
          Swal.fire('Eliminado');
          this.cargar();
        });
      }
    });
  }

  ver(id: number): void {
    this.router.navigate(['/verVeterinaria', id]);
  }

  editar(id: number): void {
    this.router.navigate(['/editarVeterinaria', id]);
  }

  guardar(): void {
    this.router.navigate(['/guardarVeterinaria']);
  }
}