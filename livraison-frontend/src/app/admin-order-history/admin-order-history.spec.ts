import { ComponentFixture, TestBed } from '@angular/core/testing';
import { AdminOrderHistory } from './admin-order-history';

describe('AdminOrderHistory', () => {
  let component: AdminOrderHistory;
  let fixture: ComponentFixture<AdminOrderHistory>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AdminOrderHistory],
    }).compileComponents();

    fixture = TestBed.createComponent(AdminOrderHistory);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
