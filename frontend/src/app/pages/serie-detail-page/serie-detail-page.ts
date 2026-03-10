import { Component, Input, OnInit } from '@angular/core';
import { ActivatedRoute, Router, RouterModule } from '@angular/router';
import { SerieService } from '../../services/serie-service';
import { AsyncPipe, CommonModule } from '@angular/common';
import { Serie } from '../../models/serie-model';
import { Episode } from '../../models/episode-model';
import { Observable, of, switchMap } from 'rxjs';
import { CarouselSerieComponent } from '../../components/carousel-serie-component/carousel-serie-component';
import { NavBarMainComponent } from '../../components/nav-bar-main-component/nav-bar-main-component';
import { RenderizaSerieComponent } from '../../components/renderiza-serie-component/renderiza-serie-component';
import { CarouselSeasonComponent } from '../../components/carousel-season-component/carousel-season-component';

@Component({
  selector: 'app-serie-detail-page',
  imports: [CommonModule,
    RenderizaSerieComponent,
    CarouselSeasonComponent,
    AsyncPipe,
    RouterModule,
    NavBarMainComponent,],
  templateUrl: './serie-detail-page.html',
  styleUrl: './serie-detail-page.scss',
})
export class SerieDetailPage implements OnInit {
  serie$!: Observable<Serie>;

  constructor(
    private route: ActivatedRoute,
    private serieService: SerieService,
    private router: Router
  ) {}

  ngOnInit(): void {
    const serieId = this.route.snapshot.paramMap.get('id');
    if (serieId) {
      this.serie$ = this.serieService.getSerie(parseInt(serieId));
    }
  }

  abrirEpisodio(ep: Episode) {
    this.router.navigate(['/player', ep.id]);
  }

  voltar() {
    this.router.navigate(['/series']);
  }


}
