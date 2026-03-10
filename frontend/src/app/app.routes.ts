import { Routes } from '@angular/router';
import { MainPage } from './pages/main-page/main-page';
import { ErrorPage } from './pages/error-page/error-page';
import { MoviesPage } from './pages/movies-page/movies-page';
import { MovieDetailPage } from './pages/movie-detail-page/movie-detail-page';
import { PlayerComponent } from './components/player-component/player-component';
import { MoviesSearchPage } from './pages/movies-search-page/movies-search-page';
import { SeriesPage } from './pages/series-page/series-page';
import { SerieDetailPage } from './pages/serie-detail-page/serie-detail-page';
import { SeriePlayerPage } from './pages/serie-player-page/serie-player-page';

export const routes: Routes = [
  {path: "home", component: MainPage},
  {path: "filmes", component: MoviesPage},
  {path: "filme/:id", component: MovieDetailPage},
  {path: "assistir/:id", component: PlayerComponent},
  {path: "filmes/pesquisa/:query", component: MoviesSearchPage},
  {path: "series", component: SeriesPage},
  {path: "serie/:id", component: SerieDetailPage},
  {path: "player/:id", component: SeriePlayerPage},
  {path: '', redirectTo: 'home', pathMatch: 'full' },
  {path: '**', component: ErrorPage}
];
