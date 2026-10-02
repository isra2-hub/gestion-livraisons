import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ForgotPasswordLivreur } from './forgot-password-livreur';

describe('ForgotPasswordLivreur', () => {
  let component: ForgotPasswordLivreur;
  let fixture: ComponentFixture<ForgotPasswordLivreur>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ForgotPasswordLivreur],
    }).compileComponents();

    fixture = TestBed.createComponent(ForgotPasswordLivreur);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
