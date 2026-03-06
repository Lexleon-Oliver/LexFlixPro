import { ComponentFixture, TestBed } from '@angular/core/testing';

import { UserScoreCircleComponent } from './user-score-circle-component';

describe('UserScoreCircleComponent', () => {
  let component: UserScoreCircleComponent;
  let fixture: ComponentFixture<UserScoreCircleComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [UserScoreCircleComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(UserScoreCircleComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
