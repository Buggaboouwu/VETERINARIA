import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { ServiceWs } from '../../../Service/service-ws';
import { FormsModule } from '@angular/forms';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-guardar-cliente',
  imports: [FormsModule],
  templateUrl: './guardar-cliente.html',
  styleUrl: './guardar-cliente.css'
})
export class GuardarCliente {

  cliente: any = {
    nombre: '',
    direccion: '',
    contacto: '',
    veterinariaId: ''
  };

  constructor(private service: ServiceWs, private router: Router) {}

  guardar(): void {
    this.service.guardarCliente(this.cliente).subscribe({
      next: () => {
        Swal.fire('registrado correctamente');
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