import { TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { Chatboot } from './chatboot';

describe('Chatboot', () => {
  let service: Chatboot;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient()]
    });
    service = TestBed.inject(Chatboot);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
