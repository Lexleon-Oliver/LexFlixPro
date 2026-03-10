import { Injectable } from '@angular/core';
import { environment } from '../../environments/environment.prod';
import { HttpClient } from '@angular/common/http';
import { Observable, shareReplay } from 'rxjs';
import { Serie } from '../models/serie-model';

@Injectable({
  providedIn: 'root',
})
export class SerieService {
  private baseUrl = `${environment.apiUrl}/series`;

  // Cache para a lista de séries (apenas uma chave, pois não tem paginação)
  private seriesListCache$: Observable<Serie[]> | null = null;

  // Cache para séries individuais por ID
  private serieCache = new Map<number, Observable<Serie>>();

  constructor(private http: HttpClient) {}

  /**
   * Retorna a lista de todas as séries com cache
   */
  listSeries(): Observable<Serie[]> {
    if (!this.seriesListCache$) {
      this.seriesListCache$ = this.http
        .get<Serie[]>(this.baseUrl)
        .pipe(
          shareReplay(1) // Compartilha a última emissão com novos assinantes
        );
    }

    return this.seriesListCache$;
  }

  /**
   * Retorna uma série específica por ID com cache
   */
  getSerie(id: number): Observable<Serie> {
    if (!this.serieCache.has(id)) {
      const serie$ = this.http
        .get<Serie>(`${this.baseUrl}/${id}`)
        .pipe(
          shareReplay(1)
        );

      this.serieCache.set(id, serie$);
    }

    return this.serieCache.get(id)!;
  }

  /**
   * Método para limpar o cache da lista de séries
   * Útil quando você precisa forçar uma nova requisição
   */
  clearSeriesListCache(): void {
    this.seriesListCache$ = null;
  }

  /**
   * Método para limpar o cache de uma série específica
   */
  clearSerieCache(id: number): void {
    this.serieCache.delete(id);
  }

  /**
   * Método para limpar todo o cache de séries
   */
  clearAllCache(): void {
    this.seriesListCache$ = null;
    this.serieCache.clear();
  }
}
