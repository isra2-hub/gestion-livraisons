import { ComponentFixture, TestBed } from '@angular/core/testing';
import { AddLivreur } from './add-livreur';

describe('AddLivreur', () => {
  let component: AddLivreur;
  let fixture: ComponentFixture<AddLivreur>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AddLivreur],
    }).compileComponents();

    fixture = TestBed.createComponent(AddLivreur);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
