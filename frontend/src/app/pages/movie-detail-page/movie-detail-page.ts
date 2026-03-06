import { Component, OnInit } from '@angular/core';
import { NavBarMainComponent } from '../../components/nav-bar-main-component/nav-bar-main-component';
import { RenderizaMidiaComponent } from '../../components/renderiza-midia-component/renderiza-midia-component';
import { AsyncPipe } from '@angular/common';
import { Observable, switchMap } from 'rxjs';
import { Filme } from '../../models/filme-model';
import { Rating } from '../../enums/rating-enum';
import { FilmeService } from '../../services/filme-service';
import { ActivatedRoute } from '@angular/router';

@Component({
  selector: 'app-movie-detail-page',
  standalone: true,
  imports: [
    NavBarMainComponent,
    RenderizaMidiaComponent,
    AsyncPipe
  ],
  templateUrl: './movie-detail-page.html',
  styleUrl: './movie-detail-page.scss',
})
export class MovieDetailPage implements OnInit {

  filmeToBanner$!: Observable<Filme>;

  constructor(
    private filmeService: FilmeService,
    private activatedRoute: ActivatedRoute
  ) {}

  ngOnInit(): void {
      this.filmeToBanner$ = this.activatedRoute.params.pipe(
      switchMap(params => {
        const id = params['id']; // ou params.id dependendo da sua rota
        return this.filmeService.getMovieById(id);
      })
    );
    }

  salvarAvaliacao(event: { id: number; rating: Rating }) {
    this.filmeToBanner$ =
    this.filmeService.avaliarFilme(event.id, event.rating);

  }
}
