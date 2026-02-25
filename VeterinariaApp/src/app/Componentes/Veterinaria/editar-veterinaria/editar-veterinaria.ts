import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { ServiceWs } from '../../../Service/service-ws';
import { FormsModule } from '@angular/forms';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-editar-veterinaria',
  imports: [FormsModule],
  templateUrl: './editar-veterinaria.html',
  styleUrl: './editar-veterinaria.css'
})
export class EditarVeterinaria implements OnInit {

  veterinaria: any = {
    nombre: '',
    direccion: '',
    telefono: ''
  };
  id: number = 0;

  constructor(private service: ServiceWs, private router: Router, private route: ActivatedRoute) {}

  ngOnInit(): void {
    this.id = this.route.snapshot.params['id'];
    this.service.buscarVeterinaria(this.id).subscribe(data => {
      this.veterinaria = data;
    });
  }

  editar(): void {
    this.service.editarVeterinaria(this.id, this.veterinaria).subscribe({
      next: () => {
        Swal.fire('actualizada correctamente');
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