import { ComponentFixture, TestBed } from '@angular/core/testing';

import { SeriePlayerPage } from './serie-player-page';

describe('SeriePlayerPage', () => {
  let component: SeriePlayerPage;
  let fixture: ComponentFixture<SeriePlayerPage>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [SeriePlayerPage]
    })
    .compileComponents();

    fixture = TestBed.createComponent(SeriePlayerPage);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
