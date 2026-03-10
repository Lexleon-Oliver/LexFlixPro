import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CarouselSeasonComponent } from './carousel-season-component';

describe('CarouselSeasonComponent', () => {
  let component: CarouselSeasonComponent;
  let fixture: ComponentFixture<CarouselSeasonComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CarouselSeasonComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CarouselSeasonComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
