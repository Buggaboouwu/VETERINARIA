import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { ServiceWs } from '../../../Service/service-ws';
import { FormsModule } from '@angular/forms';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-editar-responsable',
  imports: [FormsModule],
  templateUrl: './editar-responsable.html',
  styleUrl: './editar-responsable.css'
})
export class EditarResponsable implements OnInit {

  responsable: any = {
    nombre: '',
    contacto: '',
    veterinariaId: ''
  };
  id: number = 0;

  constructor(private service: ServiceWs, private router: Router, private route: ActivatedRoute) {}

  ngOnInit(): void {
    this.id = this.route.snapshot.params['id'];
    this.service.buscarResponsable(this.id).subscribe(data => {
      this.responsable = data;
    });
  }

  editar(): void {
    this.service.editarResponsable(this.id, this.responsable).subscribe({
      next: () => {
        Swal.fire('actualizado correctamente');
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