import { Episode } from "./episode-model"

export interface Season {
  id: number
  seasonNumber: number
  name: string
  posterPath: string
  airDate: string
  episodeCount: number
  episodes: Episode[]
}
