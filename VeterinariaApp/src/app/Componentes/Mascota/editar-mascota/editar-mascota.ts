import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { ServiceWs } from '../../../Service/service-ws';
import { FormsModule } from '@angular/forms';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-editar-mascota',
  imports: [FormsModule],
  templateUrl: './editar-mascota.html',
  styleUrl: './editar-mascota.css'
})
export class EditarMascota implements OnInit {

  mascota: any = {
    nombre: '',
    raza: '',
    edad: '',
    razonCita: '',
    clienteId: '',
    responsableId: '',
    veterinariaId: ''
  };
  id: number = 0;

  constructor(private service: ServiceWs, private router: Router, private route: ActivatedRoute) { }

  ngOnInit(): void {
    this.id = this.route.snapshot.params['id'];
    this.service.buscarMascota(this.id).subscribe(data => {
      this.mascota = data;
    });
  }

  editar(): void {
    this.service.editarMascota(this.id, this.mascota).subscribe({
      next: () => {
        Swal.fire('actualizada correctamente');
        this.router.navigate(['/listarMascota']);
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
    this.router.navigate(['/listarMascota']);
  }
}