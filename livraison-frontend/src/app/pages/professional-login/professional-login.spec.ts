import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ProfessionalLogin } from './professional-login';

describe('ProfessionalLogin', () => {
  let component: ProfessionalLogin;
  let fixture: ComponentFixture<ProfessionalLogin>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ProfessionalLogin],
    }).compileComponents();

    fixture = TestBed.createComponent(ProfessionalLogin);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
