import { Routes } from '@angular/router';
import { ListarVeterinaria } from './Componentes/Veterinaria/listar-veterinaria/listar-veterinaria';
import { GuardarVeterinaria } from './Componentes/Veterinaria/guardar-veterinaria/guardar-veterinaria';
import { EditarVeterinaria } from './Componentes/Veterinaria/editar-veterinaria/editar-veterinaria';
import { VerVeterinaria } from './Componentes/Veterinaria/ver-veterinaria/ver-veterinaria';

import { ListarCliente } from './Componentes/Cliente/listar-cliente/listar-cliente';
import { GuardarCliente } from './Componentes/Cliente/guardar-cliente/guardar-cliente';
import { EditarCliente } from './Componentes/Cliente/editar-cliente/editar-cliente';

import { ListarResponsable } from './Componentes/Responsable/listar-responsable/listar-responsable';
import { GuardarResponsable } from './Componentes/Responsable/guardar-responsable/guardar-responsable';
import { EditarResponsable } from './Componentes/Responsable/editar-responsable/editar-responsable';

import { ListarMascota } from './Componentes/Mascota/listar-mascota/listar-mascota';
import { GuardarMascota } from './Componentes/Mascota/guardar-mascota/guardar-mascota';
import { EditarMascota } from './Componentes/Mascota/editar-mascota/editar-mascota';
import { Inicio } from './Componentes/inicio/inicio';
export const routes: Routes = [
    // VETERINARIA
    { path: 'listarVeterinaria', component: ListarVeterinaria },
    { path: 'guardarVeterinaria', component: GuardarVeterinaria },
    { path: 'editarVeterinaria/:id', component: EditarVeterinaria },
    { path: 'verVeterinaria/:id', component: VerVeterinaria },

    // CLIENTE
    { path: 'listarCliente', component: ListarCliente },
    { path: 'guardarCliente', component: GuardarCliente },
    { path: 'editarCliente/:id', component: EditarCliente },

    // RESPONSABLE
    { path: 'listarResponsable', component: ListarResponsable },
    { path: 'guardarResponsable', component: GuardarResponsable },
    { path: 'editarResponsable/:id', component: EditarResponsable },

    // MASCOTA
    { path: 'listarMascota', component: ListarMascota },
    { path: 'guardarMascota', component: GuardarMascota },
    { path: 'editarMascota/:id', component: EditarMascota },

    // default
    //{ path: '', redirectTo: 'listarVeterinaria', pathMatch: 'full' }

    { path: 'inicio', component: Inicio },
{ path: '', redirectTo: 'inicio', pathMatch: 'full' }


];