import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { ServiceWs } from '../../../Service/service-ws';
import { FormsModule } from '@angular/forms';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-guardar-mascota',
  imports: [FormsModule],
  templateUrl: './guardar-mascota.html',
  styleUrl: './guardar-mascota.css'
})
export class GuardarMascota {

  mascota: any = {
    nombre: '',
    raza: '',
    edad: '',
    razonCita: '',
    clienteId: '',
    responsableId: '',
    veterinariaId: ''
  };

  constructor(private service: ServiceWs, private router: Router) { }

  guardar(): void {
    this.service.guardarMascota(this.mascota).subscribe({
      next: () => {
        Swal.fire('registrada correctamente');
        this.router.navigate(['/listarMascota']);
      },
      error: (err) => {
        if (err.status === 409) {
          Swal.fire('Ya existe ese cliente');
        } else if (err.status === 400) {
          Swal.fire('Datos inválidos', err.error);
        } else {
          Swal.fire('Ocurrió un error');
        }
      }
    });
  }

  cancelar(): void {
    this.router.navigate(['/listarMascota']);
  }
}