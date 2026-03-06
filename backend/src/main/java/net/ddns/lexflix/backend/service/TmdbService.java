package net.ddns.lexflix.backend.service;

import net.ddns.lexflix.backend.dto.TmdbMovieResponse;
import net.ddns.lexflix.backend.dto.TmdbReleaseDatesResponse;
import net.ddns.lexflix.backend.entity.Movie;
import net.ddns.lexflix.backend.model.TmdbClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class TmdbService {

    private final TmdbClient tmdbClient;

    @Value("${tmdb.api.key}")
    private String apiKey;

    public TmdbService(TmdbClient tmdbClient) {
        this.tmdbClient = tmdbClient;
    }


    public TmdbMovieResponse getMovieDtoById(int id) {
        return tmdbClient.getMovieById(id, apiKey, "pt-BR");
    }

    public TmdbReleaseDatesResponse getRelaseDateById(int tmdbId) {
        return tmdbClient.getReleaseDates(tmdbId, apiKey);
    }

    public Movie convertToEntity(TmdbMovieResponse response) {

        Movie movie = new Movie();
        movie.setTmdbId(response.id);
        movie.setImdbId(response.imdbId);
        movie.setTitle(response.title);
        movie.setOriginalTitle(response.originalTitle);
        movie.setOverview(response.overview);
        movie.setTagline(response.tagline);
        if (response.releaseDate != null && !response.releaseDate.isEmpty()) {
            movie.setReleaseDate(LocalDate.parse(response.releaseDate));
        }
        movie.setRuntime(response.runtime);
        movie.setStatus(response.status);
        movie.setPosterPath(response.posterPath);
        movie.setBackdropPath(response.backdropPath);
        movie.setVoteAverage(response.voteAverage);
        movie.setVoteCount(response.voteCount);
        movie.setPopularity(response.popularity);

        return movie;
    }


}
