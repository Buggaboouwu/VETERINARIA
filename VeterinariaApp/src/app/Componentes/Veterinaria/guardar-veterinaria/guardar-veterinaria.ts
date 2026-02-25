import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { ServiceWs } from '../../../Service/service-ws';
import { FormsModule } from '@angular/forms';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-guardar-veterinaria',
  imports: [FormsModule],
  templateUrl: './guardar-veterinaria.html',
  styleUrl: './guardar-veterinaria.css'
})
export class GuardarVeterinaria {

  veterinaria: any = {
    nombre: '',
    direccion: '',
    telefono: ''
  };

  constructor(private service: ServiceWs, private router: Router) {}

  guardar(): void {
    this.service.guardarVeterinaria(this.veterinaria).subscribe({
      next: () => {
        Swal.fire('registrada correctamente');
        this.router.navigate(['/listarVeterinaria']);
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
    this.router.navigate(['/listarVeterinaria']);
  }
}