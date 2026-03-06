import { Rating } from "../enums/rating-enum";
import { Genre } from "./genre-model";

export interface Filme {
  id: number;
  tmdbId: number;
  imdbId: string;

  title: string;
  originalTitle: string;
  overview: string;
  tagline: string;

  posterPath: string;
  posterUrl: string;
  backdropPath: string;

  midiaPath: string;

  releaseDate: string; // pode converter para Date depois se quiser
  runtime: number;
  status: string;

  popularity: number;
  voteAverage: number;
  voteCount: number;

  certification: string;

  myVote: Rating;

  genres: Genre[];
}
