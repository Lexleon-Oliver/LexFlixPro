import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RenderizaSerieComponent } from './renderiza-serie-component';

describe('RenderizaSerieComponent', () => {
  let component: RenderizaSerieComponent;
  let fixture: ComponentFixture<RenderizaSerieComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RenderizaSerieComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(RenderizaSerieComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
