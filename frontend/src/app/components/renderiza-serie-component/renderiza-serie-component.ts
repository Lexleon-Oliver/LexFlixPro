import { Component, EventEmitter, Input, Output } from '@angular/core';
import { Serie } from '../../models/serie-model';
import { Rating } from '../../enums/rating-enum';
import { RATING_CONFIG } from '../../enums/rating-enum-config';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { UserScoreCircleComponent } from '../user-score-circle-component/user-score-circle-component';

@Component({
  selector: 'app-renderiza-serie-component',
  standalone: true,
  imports: [
    CommonModule,
    UserScoreCircleComponent

  ],
  templateUrl: './renderiza-serie-component.html',
  styleUrl: './renderiza-serie-component.scss',
})
export class RenderizaSerieComponent {

  @Input() serieToBanner?: Serie;
    // renderiza-serie.component.ts (adicione)
  @Input() modoDetalhes: boolean = false; // false = modo catálogo, true = modo detalhes
  @Output() verDetalhes = new EventEmitter<Serie>();


  modalAberto = false;

  constructor(private router: Router) {}


  abrirModal() {
    this.modalAberto = true;
  }

  onVerDetalhes() {
    if (this.serieToBanner) {
      this.verDetalhes.emit(this.serieToBanner);
    }
  }

  get votePercent(): number {
    return this.serieToBanner
      ? Math.round(this.serieToBanner.voteAverage * 10)
      : 0;
  }


}
