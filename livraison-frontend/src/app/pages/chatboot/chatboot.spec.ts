import { ComponentFixture, TestBed } from '@angular/core/testing';
import { of } from 'rxjs';
import { Chatboot as ChatbootService } from '../../chatboot';
import { Chatboot } from './chatboot';

describe('Chatboot', () => {
  let component: Chatboot;
  let fixture: ComponentFixture<Chatboot>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Chatboot],
      providers: [
        {
          provide: ChatbootService,
          useValue: { sendMessage: () => of({ response: 'Test response' }) }
        }
      ],
    }).compileComponents();

    fixture = TestBed.createComponent(Chatboot);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
