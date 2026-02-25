import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class ServiceWs {

  private urlVeterinaria = 'http://localhost:9000/veterinaria';
  private urlCliente = 'http://localhost:9000/cliente';
  private urlResponsable = 'http://localhost:9000/responsable';
  private urlMascota = 'http://localhost:9000/mascota';

  constructor(private http: HttpClient) {}

  // VETERINARIA
  verVeterinaria(id: number): Observable<any> {
    return this.http.get(`${this.urlVeterinaria}/ver/${id}`);
}
  listarVeterinarias(): Observable<any> {
    return this.http.get(this.urlVeterinaria);
  }
  guardarVeterinaria(veterinaria: any): Observable<any> {
    return this.http.post(this.urlVeterinaria, veterinaria, { responseType: 'text' });
  }
  buscarVeterinaria(id: number): Observable<any> {
    return this.http.get(`${this.urlVeterinaria}/${id}`);
  }
  editarVeterinaria(id: number, veterinaria: any): Observable<any> {
    return this.http.put(`${this.urlVeterinaria}/${id}`, veterinaria, { responseType: 'text' });
  }
  eliminarVeterinaria(id: number): Observable<any> {
    return this.http.delete(`${this.urlVeterinaria}/${id}`, { responseType: 'text' });
  }
  listarClientesPorVeterinaria(id: number): Observable<any> {
    return this.http.get(`${this.urlVeterinaria}/clientes/${id}`);
  }
  listarResponsablesPorVeterinaria(id: number): Observable<any> {
    return this.http.get(`${this.urlVeterinaria}/responsables/${id}`);
  }
  listarMascotasPorVeterinaria(id: number): Observable<any> {
    return this.http.get(`${this.urlVeterinaria}/mascotas/${id}`);
  }

  // CLIENTE
  listarClientes(): Observable<any> {
    return this.http.get(this.urlCliente);
  }
  guardarCliente(cliente: any): Observable<any> {
    return this.http.post(this.urlCliente, cliente, { responseType: 'text' });
  }
  buscarCliente(id: number): Observable<any> {
    return this.http.get(`${this.urlCliente}/${id}`);
  }
  editarCliente(id: number, cliente: any): Observable<any> {
    return this.http.put(`${this.urlCliente}/${id}`, cliente, { responseType: 'text' });
  }
  eliminarCliente(id: number): Observable<any> {
    return this.http.delete(`${this.urlCliente}/${id}`, { responseType: 'text' });
  }

  // RESPONSABLE
  listarResponsables(): Observable<any> {
    return this.http.get(this.urlResponsable);
  }
  guardarResponsable(responsable: any): Observable<any> {
    return this.http.post(this.urlResponsable, responsable, { responseType: 'text' });
  }
  buscarResponsable(id: number): Observable<any> {
    return this.http.get(`${this.urlResponsable}/${id}`);
  }
  editarResponsable(id: number, responsable: any): Observable<any> {
    return this.http.put(`${this.urlResponsable}/${id}`, responsable, { responseType: 'text' });
  }
  eliminarResponsable(id: number): Observable<any> {
    return this.http.delete(`${this.urlResponsable}/${id}`, { responseType: 'text' });
  }

  // MASCOTA
  listarMascotas(): Observable<any> {
    return this.http.get(this.urlMascota);
  }
  guardarMascota(mascota: any): Observable<any> {
    return this.http.post(this.urlMascota, mascota, { responseType: 'text' });
  }
  buscarMascota(id: number): Observable<any> {
    return this.http.get(`${this.urlMascota}/${id}`);
  }
  editarMascota(id: number, mascota: any): Observable<any> {
    return this.http.put(`${this.urlMascota}/${id}`, mascota, { responseType: 'text' });
  }
  eliminarMascota(id: number): Observable<any> {
    return this.http.delete(`${this.urlMascota}/${id}`, { responseType: 'text' });
  }
}