import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ListarResponsable } from './listar-responsable';

describe('ListarResponsable', () => {
  let component: ListarResponsable;
  let fixture: ComponentFixture<ListarResponsable>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ListarResponsable]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ListarResponsable);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
