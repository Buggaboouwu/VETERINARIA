import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { ServiceWs } from '../../../Service/service-ws';
import { FormsModule } from '@angular/forms';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-guardar-responsable',
  imports: [FormsModule],
  templateUrl: './guardar-responsable.html',
  styleUrl: './guardar-responsable.css'
})
export class GuardarResponsable {

  responsable: any = {
    nombre: '',
    contacto: '',
    veterinariaId: ''
  };

  constructor(private service: ServiceWs, private router: Router) {}

  guardar(): void {
    this.service.guardarResponsable(this.responsable).subscribe({
      next: () => {
        Swal.fire('registrado correctamente', 'success');
        this.router.navigate(['/listarResponsable']);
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
    this.router.navigate(['/listarResponsable']);
  }
}