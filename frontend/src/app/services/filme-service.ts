import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { PosterFilme } from '../models/poster-filme-model';
import { Observable, of, shareReplay, tap } from 'rxjs';
import { Page } from '../models/page-model';
import { Filme } from '../models/filme-model';
import { Rating } from '../enums/rating-enum';
import { environment } from '../../environments/environment.prod';

@Injectable({
  providedIn: 'root',
})
export class FilmeService {

  private recentCache = new Map<string, Observable<Page<PosterFilme>>>();
  private movieCache = new Map<string, Observable<Filme>>();
  private genreCache = new Map<string, Observable<Page<PosterFilme>>>();
  private searchCache = new Map<string, Observable<Page<PosterFilme>>>();
  private lastSearchTerm: string | null = null;
  private baseUrl = `${environment.apiUrl}/movies`;

  constructor(private http: HttpClient) {}

  // ================================
  // CACHE DE RECENTES E POPULARES
  // ================================

  getRecentPopularMovies(page: number = 0, size: number = 20): Observable<Page<PosterFilme>> {

    const key = `${page}-${size}`;

    if (!this.recentCache.has(key)) {

      let params = new HttpParams()
        .set('page', page)
        .set('size', size);

      const request$ = this.http
        .get<Page<PosterFilme>>(`${this.baseUrl}/carousel/recent`, { params })
        .pipe(shareReplay(1));

      this.recentCache.set(key, request$);
    }

    return this.recentCache.get(key)!;
  }

  // ================================
  // CACHE POR ID
  // ================================

  getMovieById(id: number): Observable<Filme> {

    const key = `${id}`;

    if (!this.movieCache.has(key)) {

      const movie$ = this.http
        .get<Filme>(`${this.baseUrl}/${id}`)
        .pipe(
          shareReplay(1)
        );

      this.movieCache.set(key, movie$);
    }

    return this.movieCache.get(key)!;
  }

  // ================================
  // CACHE POR GÊNERO
  // ================================

  getMoviesByGenre(
    genreId: number,
    page: number = 0,
    size: number = 20
  ): Observable<Page<PosterFilme>> {

    const key = `${genreId}-${page}-${size}`;

    if (!this.genreCache.has(key)) {

      let params = new HttpParams()
        .set('genreId', genreId)
        .set('page', page)
        .set('size', size);

      const request$ = this.http
        .get<Page<PosterFilme>>(`${this.baseUrl}/carousel/genre`, { params })
        .pipe(shareReplay(1));

      this.genreCache.set(key, request$);
    }

    return this.genreCache.get(key)!;
  }

  // ================================
  // AVALIAR FILME + ATUALIZAR CACHE
  // ================================

  avaliarFilme(id: number, rating: Rating): Observable<Filme> {

    return this.http
      .post<Filme>(`${this.baseUrl}/${id}/rating`, { rating })
      .pipe(
        tap(updatedMovie => {

          // Atualiza cache do filme específico
          const updated$ = of(updatedMovie).pipe(shareReplay(1));
          this.movieCache.set(`${id}`, updated$);

        })
      );
  }

  // ================================
  // CACHE POR TERMO DE BUSCA
  // ================================

  searchMovies(
    term: string,
    page: number = 0,
    size: number = 20
  ): Observable<Page<PosterFilme>> {

    const normalizedTerm = term.trim().toLowerCase();

    // Se o termo mudou, limpa todo cache anterior
    if (this.lastSearchTerm !== normalizedTerm) {
      this.searchCache.clear();
      this.lastSearchTerm = normalizedTerm;
    }

    const key = `${normalizedTerm}-${page}-${size}`;

    if (!this.searchCache.has(key)) {

      let params = new HttpParams()
        .set('query', normalizedTerm)
        .set('page', page)
        .set('size', size);

      const request$ = this.http
        .get<Page<PosterFilme>>(`${this.baseUrl}/carousel/search`, { params })
        .pipe(shareReplay(1));

      this.searchCache.set(key, request$);
    }

    return this.searchCache.get(key)!;
  }

  getLatestAddedMovies() {
    return this.http.get<PosterFilme[]>(`${this.baseUrl}/carousel/latest`);
  }



}
