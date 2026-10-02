import { ComponentFixture, TestBed } from '@angular/core/testing';
import { AdminLivreurDetails } from './admin-livreur-details';

describe('AdminLivreurDetails', () => {
  let component: AdminLivreurDetails;
  let fixture: ComponentFixture<AdminLivreurDetails>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AdminLivreurDetails],
    }).compileComponents();

    fixture = TestBed.createComponent(AdminLivreurDetails);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
