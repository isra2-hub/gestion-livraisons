import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ResetPasswordLivreur } from './reset-password-livreur';

describe('ResetPasswordLivreur', () => {
  let component: ResetPasswordLivreur;
  let fixture: ComponentFixture<ResetPasswordLivreur>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ResetPasswordLivreur],
    }).compileComponents();

    fixture = TestBed.createComponent(ResetPasswordLivreur);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
