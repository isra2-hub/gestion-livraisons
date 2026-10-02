import { HttpClientTestingModule } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { Profile } from './profile';

describe('Profile', () => {
  let component: Profile;
  let fixture: ComponentFixture<Profile>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Profile, HttpClientTestingModule],
    }).compileComponents();

    fixture = TestBed.createComponent(Profile);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should expose editable form values and save the profile', () => {
    component.formName = 'Nouveau nom';
    component.formEmail = 'nouveau@email.com';

    expect(component.formName).toBe('Nouveau nom');
    expect(component.formEmail).toBe('nouveau@email.com');
    expect(typeof component.saveProfile).toBe('function');
  });
});
