import { ComponentFixture, TestBed } from '@angular/core/testing';

import { SerieDetailPage } from './serie-detail-page';

describe('SerieDetailPage', () => {
  let component: SerieDetailPage;
  let fixture: ComponentFixture<SerieDetailPage>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [SerieDetailPage]
    })
    .compileComponents();

    fixture = TestBed.createComponent(SerieDetailPage);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
