import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CarouselSerieComponent } from './carousel-serie-component';

describe('CarouselSerieComponent', () => {
  let component: CarouselSerieComponent;
  let fixture: ComponentFixture<CarouselSerieComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CarouselSerieComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CarouselSerieComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
