import { Component, OnInit } from '@angular/core';
import { MainPage } from '../main-page/main-page';
import { CarouselComponent } from "../../components/carousel-component/carousel-component";
import { Router } from '@angular/router';
import { PosterFilme } from '../../models/poster-filme-model';
import { FilmeService } from '../../services/filme-service';
import { Observable } from 'rxjs';
import { CommonModule } from '@angular/common';
import { CarouselState } from '../../models/carousel-state';


@Component({
  selector: 'app-movies-page',
  standalone: true,
  imports: [
    MainPage,
    CarouselComponent,
    CommonModule
],
  templateUrl: './movies-page.html',
  styleUrl: './movies-page.scss',
})
export class MoviesPage implements OnInit {

  genres = [
    { id: 28, nome: 'Ação' },
    { id: 16, nome: 'Animação' },
    { id: 12, nome: 'Aventura' },
    { id: 35, nome: 'Comédia' },
    { id: 80, nome: 'Crime' },
    { id: 99, nome: 'Documentário' },
    { id: 18, nome: 'Drama' },
    { id: 10751, nome: 'Família' },
    { id: 14, nome: 'Fantasia' },
    { id: 878, nome: 'Ficção Científica' },
    { id: 10752, nome: 'Guerra' },
    { id: 36, nome: 'História' },
    { id: 9648, nome: 'Mistério' },
    { id: 10749, nome: 'Romance' },
    { id: 27, nome: 'Terror' },
    { id: 53, nome: 'Thriller' },
  ];
  carousels: CarouselState[] = [];
  genreCarousels: {
    titulo: string;
    posters$: Observable<PosterFilme[]>;
  }[] = [];

  constructor(
    private router: Router,
    private filmeService: FilmeService,
  ) {}

  ngOnInit(): void {
    this.carousels = [];

      // POPULAR
    this.filmeService.getRecentPopularMovies(0, 20)
      .subscribe(page => {
        this.carousels.push({
          titulo: 'Novidades',
          tipo: 'popular',
          posters: page.content,
          page: 0,
          totalPages: page.totalPages
        });
      });

    // LATEST
    this.filmeService.getLatestAddedMovies()
      .subscribe(movies => {
        this.carousels.push({
          titulo: 'Últimos Adicionados',
          tipo: 'latest',
          posters: movies,
          page: 0,
          totalPages: 1
        });
      });

        // GENRES
    this.genres.forEach(genre => {
      this.filmeService.getMoviesByGenre(genre.id, 0, 10)
        .subscribe(page => {
          this.carousels.push({
            titulo: genre.nome,
            tipo: 'genre',
            genreId: genre.id,
            posters: page.content,
            page: 0,
            totalPages: page.totalPages
          });
        });
    });

  }

  selecionarFilme(id: number) {
    this.router.navigate(['/filme', id]);
  }

  carregarMais(carousel: CarouselState) {
      if (carousel.loading) return;
      if (carousel.page + 1 >= carousel.totalPages) return;

      carousel.loading = true;

      const nextPage = carousel.page + 1;
      let request$;
      switch (carousel.tipo) {
        case 'popular':
          request$ = this.filmeService.getRecentPopularMovies(nextPage, 20);
          break;

        case 'genre':
          request$ = this.filmeService.getMoviesByGenre(
            carousel.genreId!,
            nextPage,
            20
          );
          break;
        case 'search':
          request$ = this.filmeService.searchMovies(
            carousel.searchTerm!,
            nextPage,
            20
          );
          break;

        default:
          carousel.loading = false;
          return;
      }

      request$.subscribe({
        next: page => {
          carousel.posters = [
            ...carousel.posters,
            ...page.content
          ];
          carousel.page = nextPage;
        },
        complete: () => {
          carousel.loading = false;
        },
        error: () => {
          carousel.loading = false;
        }
      });
  }
}
