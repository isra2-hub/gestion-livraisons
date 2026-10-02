import { ComponentFixture, TestBed } from '@angular/core/testing';
import { AdminLivreurPayments } from './admin-livreur-payments';

describe('AdminLivreurPayments', () => {
  let component: AdminLivreurPayments;
  let fixture: ComponentFixture<AdminLivreurPayments>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AdminLivreurPayments],
    }).compileComponents();

    fixture = TestBed.createComponent(AdminLivreurPayments);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
