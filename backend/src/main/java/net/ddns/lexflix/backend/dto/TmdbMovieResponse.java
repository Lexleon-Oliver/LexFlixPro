package net.ddns.lexflix.backend.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class TmdbMovieResponse {

    public Integer id;

    @JsonProperty("imdb_id")
    public String imdbId;

    public String title;

    @JsonProperty("original_title")
    public String originalTitle;

    public String overview;
    public String tagline;

    @JsonProperty("release_date")
    public String releaseDate;

    public Integer runtime;
    public String status;

    @JsonProperty("poster_path")
    public String posterPath;

    @JsonProperty("backdrop_path")
    public String backdropPath;

    @JsonProperty("vote_average")
    public Double voteAverage;

    @JsonProperty("vote_count")
    public Integer voteCount;

    public Double popularity;

    public List<GenreDTO> genres;
}