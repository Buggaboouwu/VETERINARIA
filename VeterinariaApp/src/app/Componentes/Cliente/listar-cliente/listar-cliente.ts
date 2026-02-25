import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { ServiceWs } from '../../../Service/service-ws';
import { CommonModule } from '@angular/common';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-listar-cliente',
  imports: [CommonModule],
  templateUrl: './listar-cliente.html',
  styleUrl: './listar-cliente.css'
})
export class ListarCliente implements OnInit {

  clientes: any[] = [];

  constructor(private service: ServiceWs, private router: Router) {}

  ngOnInit(): void {
    this.cargar();
  }

  cargar(): void {
    this.service.listarClientes().subscribe(data => {
      this.clientes = data;
    });
  }

  eliminar(id: number): void {
    Swal.fire({
      title: '¿Estás seguro?',
      text: 'No podrás revertir esto',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: 'rgb(253, 144, 144)',
      cancelButtonColor: '#a9d5ff',
      confirmButtonText: 'Sí, eliminar',
      cancelButtonText: 'Cancelar'
    }).then(result => {
      if (result.isConfirmed) {
        this.service.eliminarCliente(id).subscribe(() => {
          Swal.fire('eliminado');
          this.cargar();
        });
      }
    });
  }

  editar(id: number): void {
    this.router.navigate(['/editarCliente', id]);
  }

  guardar(): void {
    this.router.navigate(['/guardarCliente']);
  }
}