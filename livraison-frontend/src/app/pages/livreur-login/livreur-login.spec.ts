import { ComponentFixture, TestBed } from '@angular/core/testing';
import { LovreurLogin } from './livreur-login';

describe('LovreurLogin', () => {
  let component: LovreurLogin;
  let fixture: ComponentFixture<LovreurLogin>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [LovreurLogin],
    }).compileComponents();

    fixture = TestBed.createComponent(LovreurLogin);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
