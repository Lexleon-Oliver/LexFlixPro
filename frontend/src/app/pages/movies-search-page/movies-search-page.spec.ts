import { ComponentFixture, TestBed } from '@angular/core/testing';

import { MoviesSearchPage } from './movies-search-page';

describe('MoviesSearchPage', () => {
  let component: MoviesSearchPage;
  let fixture: ComponentFixture<MoviesSearchPage>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [MoviesSearchPage]
    })
    .compileComponents();

    fixture = TestBed.createComponent(MoviesSearchPage);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
