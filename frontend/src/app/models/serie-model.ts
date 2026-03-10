import { Season } from "./season-model"

export interface Serie {
  id: number
  tmdbId: number
  title: string
  originalTitle: string
  overview: string
  posterPath: string
  backdropPath: string
  certification: string
  firstAirDate: string
  status: string
  voteAverage: number
  voteCount: number
  popularity: number
  numberOfSeasons: number
  numberOfEpisodes: number
  tagline: string
  seasons: Season[]
}
