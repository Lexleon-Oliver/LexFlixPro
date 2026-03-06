import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { MainPage } from '../main-page/main-page';
import { CarouselComponent } from '../../components/carousel-component/carousel-component';
import { CarouselState } from '../../models/carousel-state';
import { FilmeService } from '../../services/filme-service';

@Component({
  selector: 'app-movies-search-page',
  standalone: true,
  imports: [
    MainPage,
    CarouselComponent
  ],
  templateUrl: './movies-search-page.html',
  styleUrl: './movies-search-page.scss',
})
export class MoviesSearchPage implements OnInit {
  query: string = '';
  carousel!: CarouselState;

   constructor(private route: ActivatedRoute,
    private router: Router,
    private filmeService: FilmeService,
   ) {}

   ngOnInit() {
    this.route.paramMap.subscribe(params => {
      this.query = params.get('query') || '';
      console.log('Termo da pesquisa:', this.query);
      this.carousel = {
        titulo: `Resultados para "${this.query}"`,
        tipo: 'search',
        posters: [],
        page: 0,
        totalPages: 0
       };
      this.searchMovies();
    });
  }

  searchMovies() {
    this.filmeService.searchMovies(this.query, 0, 20)
    .subscribe((result) => {
      this.carousel = {
        titulo: `Resultados para "${this.query}"`,
        tipo: 'search',
        posters: result.content,
        page: 0,
        totalPages: result.totalPages
       };

    });

  }

  selecionarFilme(id: number) {
    this.router.navigate(['/filme', id]);
  }

}
