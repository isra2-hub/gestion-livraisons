import { Component, PLATFORM_ID } from '@angular/core';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, Router } from '@angular/router';
import { of } from 'rxjs';
import { NotificationService } from '../../services/notification/notification';
import { Navbar } from './navbar';

@Component({ template: '' })
class DummyComponent {}

describe('Navbar', () => {
  let component: Navbar;
  let fixture: ComponentFixture<Navbar>;
  let router: Router;
  let unreadCountCalls: number;

  beforeEach(async () => {
    localStorage.removeItem('token');
    unreadCountCalls = 0;

    await TestBed.configureTestingModule({
      imports: [Navbar, DummyComponent],
      providers: [
        provideRouter([
          { path: '', component: DummyComponent },
          { path: 'login', component: DummyComponent },
          { path: 'orders', component: DummyComponent },
          { path: 'profile', component: DummyComponent },
        ]),
        {
          provide: NotificationService,
          useValue: {
            getUnreadCount: () => {
              unreadCountCalls++;
              return of(0);
            },
          },
        },
      ],
    }).compileComponents();
  });

  it('should create', () => {
    fixture = TestBed.createComponent(Navbar);
    component = fixture.componentInstance;
    expect(component).toBeTruthy();
  });

  it('shows public links when signed out and account links when signed in', async () => {
    fixture = TestBed.createComponent(Navbar);
    component = fixture.componentInstance;
    router = TestBed.inject(Router);
    fixture.detectChanges();
    await fixture.whenStable();

    const menu = (): string => fixture.nativeElement.textContent;

    expect(menu()).toContain('Home');
    expect(menu()).toContain('Contact');
    expect(menu()).toContain('Login');
    expect(menu()).toContain('Register');
    expect(menu()).not.toContain('Mes commandes');

    localStorage.setItem('token', 'user-token');
    await router.navigateByUrl('/orders');
    fixture.detectChanges();

    expect(menu()).toContain('Mes commandes');
    expect(menu()).toContain('Notifications 🔔');
    expect(menu()).toContain('Profil');
    expect(menu()).toContain('Déconnexion');
    expect(menu()).not.toContain('Register');

    await router.navigateByUrl('/');
    fixture.detectChanges();
    expect(menu()).toContain('Mes commandes');

    localStorage.removeItem('token');
  });

  it('does not access browser auth or notifications during SSR', () => {
    TestBed.overrideProvider(PLATFORM_ID, { useValue: 'server' });
    fixture = TestBed.createComponent(Navbar);
    component = fixture.componentInstance;
    fixture.detectChanges();

    component.updateMenu();
    component.loadUnreadCount();

    expect(fixture.nativeElement.textContent).toContain('Home');
    expect(unreadCountCalls).toBe(0);
  });
});
