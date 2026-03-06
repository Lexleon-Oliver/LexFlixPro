import { PosterFilme } from "./poster-filme-model";

export interface CarouselState {
  titulo: string;
  loading?: boolean;
  tipo: 'popular' | 'latest' | 'genre' | 'search';
  searchTerm?: string;
  genreId?: number;
  posters: PosterFilme[];
  page: number;
  totalPages: number;
}
