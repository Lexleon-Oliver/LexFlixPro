import { Component, OnInit } from '@angular/core';
import { NavBarMainComponent } from '../../components/nav-bar-main-component/nav-bar-main-component';
import { RenderizaMidiaComponent } from '../../components/renderiza-midia-component/renderiza-midia-component';
import { Filme } from '../../models/filme-model';
import { PosterFilme } from '../../models/poster-filme-model';
import { FilmeService } from '../../services/filme-service';
import { EMPTY, switchMap, Observable } from 'rxjs';
import { AsyncPipe } from '@angular/common';
import { Rating } from '../../enums/rating-enum';

@Component({
  selector: 'app-main-page',
  standalone: true,
  imports: [
    NavBarMainComponent,
    RenderizaMidiaComponent,
    AsyncPipe
  ],
  templateUrl: './main-page.html',
  styleUrl: './main-page.scss',
})
export class MainPage implements OnInit {
  filmeToBanner$!: Observable<Filme>;
  posters: PosterFilme[] = [];

  constructor(
    private filmeService: FilmeService
  ) {}

  ngOnInit(): void {
    this.filmeToBanner$ = this.filmeService.getRecentPopularMovies(0, 20).pipe(
      switchMap(page => {
        this.posters = page.content;
        const randomId = this.posters[Math.floor(Math.random() * this.posters.length)].id;
        return this.filmeService.getMovieById(randomId);
      })
    );
  }

  salvarAvaliacao(event: { id: number; rating: Rating }) {
    this.filmeToBanner$ =
    this.filmeService.avaliarFilme(event.id, event.rating);

  }
}
