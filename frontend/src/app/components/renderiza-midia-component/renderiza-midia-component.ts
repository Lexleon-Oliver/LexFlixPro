import { Component, EventEmitter, Input, Output } from '@angular/core';
import { Filme } from '../../models/filme-model';
import { CommonModule } from '@angular/common';
import { MinutesToHoursPipe } from "../../pipes/minutes-hours-pipe";
import { UserScoreCircleComponent } from '../user-score-circle-component/user-score-circle-component';
import { RATING_CONFIG } from '../../enums/rating-enum-config';
import { Rating } from '../../enums/rating-enum';
import { Router } from '@angular/router';

@Component({
  selector: 'app-renderiza-midia-component',
  standalone: true,
  imports: [CommonModule, MinutesToHoursPipe, UserScoreCircleComponent],
  templateUrl: './renderiza-midia-component.html',
  styleUrl: './renderiza-midia-component.scss',
})
export class RenderizaMidiaComponent {


  @Input() filmeToBanner?: Filme;
  @Output() avaliar = new EventEmitter<{ id: number; rating: Rating }>();
  modalAberto = false;
  avaliacaoLista: {
    key: Exclude<Rating, Rating.NAO_AVALIADO>;
    value: { emoji: string; color: string; percent: number };
  }[] = Object.keys(RATING_CONFIG).map((key) => ({
    key: key as Exclude<Rating, Rating.NAO_AVALIADO>,
    value: RATING_CONFIG[key as Exclude<Rating, Rating.NAO_AVALIADO>]
  }));

  constructor(
    private router: Router
  ) {}

  getGenreNames(genres: any[] | null | undefined): string {
    if (!genres || genres.length === 0) return '';
    return genres.map(g => g.name).join(', ');
  }

  get votePercent(): number {
    return this.filmeToBanner
      ? Math.round(this.filmeToBanner.voteAverage * 10)
      : 0;
  }

  get avaliacaoConfig(){
    return RATING_CONFIG[this.filmeToBanner?.myVote as keyof typeof RATING_CONFIG];
  }

  abrirModal() {
    this.modalAberto = true;
  }

  selecionarAvaliacao(nova: Rating) {
    if (!this.filmeToBanner) return;
    this.avaliar.emit({
      id: this.filmeToBanner.id,
      rating: nova
    });
    this.modalAberto = false;
  }

  assistirFilme() {
    if (!this.filmeToBanner) return;
    this.router.navigate(['/assistir', this.filmeToBanner.id]);
  }

}
