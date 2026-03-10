import { Component, OnInit } from '@angular/core';
import { Observable } from 'rxjs';
import { Serie } from '../../models/serie-model';
import { SerieService } from '../../services/serie-service';
import { Router } from '@angular/router';
import { NavBarMainComponent } from '../../components/nav-bar-main-component/nav-bar-main-component';
import { RenderizaSerieComponent } from '../../components/renderiza-serie-component/renderiza-serie-component';
import { CarouselSerieComponent } from '../../components/carousel-serie-component/carousel-serie-component';
import { AsyncPipe } from '@angular/common';

@Component({
  selector: 'app-series-page',
  standalone: true,
  imports: [
    NavBarMainComponent,
    RenderizaSerieComponent,
    AsyncPipe,
    CarouselSerieComponent
],
  templateUrl: './series-page.html',
  styleUrl: './series-page.scss',
})
export class SeriesPage implements OnInit {
  series$!: Observable<Serie[]>; // Agora é um array de séries
  selectedSerieForBanner?: Serie; // Série selecionada para o banner principal

  constructor(
    private serieService: SerieService,
    private router: Router
  ) {}

  ngOnInit(): void {
    // Carrega todas as séries
    this.series$ = this.serieService.listSeries();

    // Seleciona uma série aleatória para o banner principal
    this.series$.subscribe(series => {
      if (series.length > 0) {
        this.selectedSerieForBanner = series[Math.floor(Math.random() * series.length)];
      }
    });
  }

  verDetalhes(serie: Serie) {
    this.router.navigate(['/serie', serie.id]);
  }

  abrirDetalhesSerie(serie: Serie) {
    this.router.navigate(['/serie', serie.id]);
  }


}
