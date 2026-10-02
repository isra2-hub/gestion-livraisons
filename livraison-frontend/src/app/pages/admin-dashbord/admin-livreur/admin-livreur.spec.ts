import { ComponentFixture, TestBed } from '@angular/core/testing';
import { AdminLivreur } from './admin-livreur';

describe('AdminLivreur', () => {
  let component: AdminLivreur;
  let fixture: ComponentFixture<AdminLivreur>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AdminLivreur],
    }).compileComponents();

    fixture = TestBed.createComponent(AdminLivreur);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
