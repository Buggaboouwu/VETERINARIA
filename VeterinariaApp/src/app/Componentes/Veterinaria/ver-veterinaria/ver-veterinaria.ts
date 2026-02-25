import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { ServiceWs} from '../../../Service/service-ws';

@Component({
  selector: 'app-ver-veterinaria',
  imports: [],
  templateUrl: './ver-veterinaria.html',
  styleUrl: './ver-veterinaria.css'
})
export class VerVeterinaria implements OnInit {

  veterinaria: any = {};
  clientes: any[] = [];
  responsables: any[] = [];
  mascotas: any[] = [];

  constructor(
    public router: Router,
    private route: ActivatedRoute,
    private service: ServiceWs,
    private changeDetector: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    
    this.service.buscarVeterinaria(id).subscribe(data => {
      this.veterinaria = data;
      this.changeDetector.detectChanges();
    });
    this.service.listarClientesPorVeterinaria(id).subscribe(data => {
      this.clientes = data;
      this.changeDetector.detectChanges();
    });
    this.service.listarResponsablesPorVeterinaria(id).subscribe(data => {
      this.responsables = data;
      this.changeDetector.detectChanges();
    });
    this.service.listarMascotasPorVeterinaria(id).subscribe(data => {
      this.mascotas = data;
      this.changeDetector.detectChanges();
    });
  }

  regresar(): void {
    this.router.navigate(['/listarVeterinaria']);
  }
}