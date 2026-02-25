import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { ServiceWs } from '../../../Service/service-ws';
import { FormsModule } from '@angular/forms';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-editar-cliente',
  imports: [FormsModule],
  templateUrl: './editar-cliente.html',
  styleUrl: './editar-cliente.css'
})
export class EditarCliente implements OnInit {

  cliente: any = {
    nombre: '',
    direccion: '',
    contacto: '',
    veterinariaId: ''
  };
  id: number = 0;

  constructor(private service: ServiceWs, private router: Router, private route: ActivatedRoute) {}

  ngOnInit(): void {
    this.id = this.route.snapshot.params['id'];
    this.service.buscarCliente(this.id).subscribe(data => {
      this.cliente = data;
    });
  }

  editar(): void {
    this.service.editarCliente(this.id, this.cliente).subscribe({
      next: () => {
        Swal.fire(' actualizado correctamente');
        this.router.navigate(['/listarCliente']);
      },
       error: (err) => {
     if (err.status === 409) {
         Swal.fire('Ya existe ese cliente');
     } else if (err.status === 400) {
         Swal.fire('Datos inválidos', err.error);
     } else {
         Swal.fire( 'Ocurrió un error');
     }
 }
    });
  }

  cancelar(): void {
    this.router.navigate(['/listarCliente']);
  }
  
}