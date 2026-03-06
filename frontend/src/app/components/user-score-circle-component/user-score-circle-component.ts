import { Component, computed, Input, signal } from '@angular/core';

@Component({
  selector: 'app-user-score-circle-component',
  standalone: true,
  imports: [],
  templateUrl: './user-score-circle-component.html',
  styleUrl: './user-score-circle-component.scss',
})
export class UserScoreCircleComponent {

  private radius = 26;
  private circumference = 2 * Math.PI * this.radius;

  private _score = signal(0);

  @Input() set score(value: number) {
    this._score.set(value ?? 0);
  }

  scoreValue = computed(() => this._score());

  dashOffset = computed(() =>
    this.circumference - (this.scoreValue() / 100) * this.circumference
  );

  get strokeColor(): string {
    const score = this._score();
    if (score >= 70) return '#00ff00';
    if (score >= 40) return '#ffff00';
    return '#ff0000';
  }

}
