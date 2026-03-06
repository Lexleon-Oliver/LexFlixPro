package net.ddns.lexflix.backend.dto;

import lombok.Data;
import net.ddns.lexflix.backend.entity.Movie;
import net.ddns.lexflix.backend.enums.MyVote;

import java.util.List;

@Data
public class MovieResponse {

    private Long id;
    private Integer tmdbId;
    private String imdbId;
    private String title;
    private String originalTitle;
    private String overview;
    private String tagline;
    private String releaseDate;
    private Integer runtime;
    private String status;
    private String posterPath;
    private String backdropPath;
    private Double voteAverage;
    private Integer voteCount;
    private Double popularity;
    private MyVote myVote;
    private String midiaPath;
    private String certification;
    private List<GenreDTO> genres;


    public static MovieResponse fromEntity(Movie movie) {

        MovieResponse dto = new MovieResponse();

        dto.id = movie.getId();
        dto.tmdbId = movie.getTmdbId();
        dto.imdbId = movie.getImdbId();
        dto.title = movie.getTitle();
        dto.originalTitle = movie.getOriginalTitle();
        dto.overview = movie.getOverview();
        dto.tagline = movie.getTagline();
        dto.releaseDate = movie.getReleaseDate().toString();
        dto.runtime = movie.getRuntime();
        dto.status = movie.getStatus();
        dto.posterPath = movie.getPosterPath();
        dto.backdropPath = movie.getBackdropPath();
        dto.voteAverage = movie.getVoteAverage();
        dto.voteCount = movie.getVoteCount();
        dto.popularity = movie.getPopularity();
        dto.myVote = movie.getMyVote();
        dto.midiaPath = movie.getMidiaPath();
        dto.certification = movie.getCertification();
        dto.genres = movie.getGenres()
                .stream()
                .map(GenreDTO::fromEntity)
                .toList();

        return dto;
    }

    public String getPosterUrl() {
        return "https://image.tmdb.org/t/p/w500" + this.posterPath;
    }
}
