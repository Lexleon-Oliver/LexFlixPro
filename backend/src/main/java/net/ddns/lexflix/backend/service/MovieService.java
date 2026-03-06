package net.ddns.lexflix.backend.service;

import net.ddns.lexflix.backend.dto.*;
import net.ddns.lexflix.backend.entity.Genre;
import net.ddns.lexflix.backend.entity.Movie;
import net.ddns.lexflix.backend.enums.MyVote;
import net.ddns.lexflix.backend.projection.MoviePosterProjection;
import net.ddns.lexflix.backend.repository.MovieRepository;

import org.springframework.core.io.UrlResource;
import org.springframework.core.io.support.ResourceRegion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpRange;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

import java.io.IOException;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class MovieService {

    private final TmdbService tmdbService;
    private final MovieRepository movieRepository;
    private final GenreService genreService;

    public MovieService(TmdbService tmdbService, MovieRepository movieRepository,  GenreService genreService) {
        this.tmdbService = tmdbService;
        this.movieRepository = movieRepository;
        this.genreService = genreService;
    }

    public MovieResponse importMovieFromTmdb(int tmdbId, ImportMovieRequest request) {

        // 1️⃣ Verifica se já existe
        Optional<Movie> existing = movieRepository.findByTmdbId(tmdbId);
        if (existing.isPresent()) {
            return MovieResponse.fromEntity(existing.get());
        }

        // 2️⃣ Busca no TMDB
        TmdbMovieResponse response = tmdbService.getMovieDtoById(tmdbId);
        TmdbReleaseDatesResponse releaseDatesResponse = tmdbService.getRelaseDateById(tmdbId);
        List<Genre> genres = genreService.sincronizarGenres(response.genres);

        // 3️⃣ Converte para entidade
        Movie movie = tmdbService.convertToEntity(response);
        movie.setMyVote(request.getMyVote());
        movie.setMidiaPath(request.getMidiaPath());
        movie.setGenres(genres);
        movie.setCertification(resolveCertification(releaseDatesResponse));


        // 4️⃣ Salva no banco
        Movie saved = movieRepository.save(movie);

        // 5️⃣ Retorna DTO resumido
        return MovieResponse.fromEntity(saved);
    }

    public List<MovieResponse> listAll() {
        return movieRepository.findAll()
                .stream()
                .map(MovieResponse::fromEntity)
                .toList();
    }

    public MovieResponse getMovieById(Long id) {
        return movieRepository.findById(id)
                .map(MovieResponse::fromEntity)
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + id));
    }

    public Page<MoviePosterDTO> getCarouselMovies(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        Page<MoviePosterProjection> movies =
                movieRepository.findAllBy(pageable);

        return movies.map(movie ->
                new MoviePosterDTO(
                        movie.getId(),
                        "https://image.tmdb.org/t/p/w500" + movie.getPosterPath()
                )
        );
    }

    public Page<MoviePosterDTO> getRecentPopularMovies(int page, int size) {

            // Calcula a data de 2 anos atrás (exata, considerando dia/mês/ano)
        LocalDate twoYearsAgo = LocalDate.now().minusYears(2);
        Pageable pageable = PageRequest.of(page, size);

        Page<MoviePosterProjection> movies =
                movieRepository.findRecentPopularMovies(twoYearsAgo, pageable);

        return movies.map(movie ->
                new MoviePosterDTO(
                        movie.getId(),
                        "https://image.tmdb.org/t/p/w500" + movie.getPosterPath()
                )
        );
    }

    public Page<MoviePosterDTO> getMoviesByGenre(
            Integer genreId,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(page, size);

        return movieRepository
                .findCarouselByGenre(genreId, pageable)
                .map(p -> new MoviePosterDTO(
                        p.getId(),
                        "https://image.tmdb.org/t/p/w500"+p.getPosterPath()
                ));
    }

    public MovieResponse ratingMovie(Long id, MyVote rating) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + id));

        movie.setMyVote(rating);
        Movie updated = movieRepository.save(movie);
        return MovieResponse.fromEntity(updated);
    }

    public List<MoviePosterDTO> getLatestAddedMovies(){
        Pageable pageable = PageRequest.of(0, 25, Sort.by(Sort.Direction.DESC, "id"));
        Page<MoviePosterProjection> movies = movieRepository.findLatestAddedMovies(pageable);
        return movies.get().map(p -> new MoviePosterDTO(
                p.getId(),
                "https://image.tmdb.org/t/p/w500"+p.getPosterPath()
        )).toList();
    }

    public Page<MoviePosterDTO> searchMovies(
            String term,
            Pageable pageable
    ) {

        if (term == null || term.trim().isEmpty()) {
            return Page.empty(pageable);
        }

        return movieRepository.searchByTitle(term.trim(), pageable)
        .map(p -> new MoviePosterDTO(
            p.getId(),
            "https://image.tmdb.org/t/p/w500"+p.getPosterPath()
        ));
    }



    private String resolveCertification(TmdbReleaseDatesResponse response) {

        // 1️⃣ tenta BR
        Optional<String> br = findCertification(response, "BR");
        if (br.isPresent()) return extractNumbers(br.get());

        // 2️⃣ tenta US e converte
        Optional<String> us = findCertification(response, "US");
        return us.map(this::mapUsToBr).orElse(null);

        // 3️⃣ fallback
    }

    private Optional<String> findCertification(TmdbReleaseDatesResponse response, String countryCode) {

        return response.getResults().stream()
                .filter(r -> countryCode.equals(r.getIso_3166_1()))
                .flatMap(r -> r.getRelease_dates().stream())
                .map(TmdbReleaseDatesResponse.ReleaseDate::getCertification)
                .filter(c -> c != null && !c.isBlank())
                .findFirst();
    }

    private String mapUsToBr(String us) {

        if (us == null) return null;

        return switch (us.trim().toUpperCase()) {
            case "G" -> "L";
            case "PG" -> "10";
            case "PG-13" -> "12";
            case "R" -> "16";
            case "NC-17" -> "18";
            default -> null;
        };
    }

    private String extractNumbers(String certification) {
        if (certification == null) return null;
        if (certification.equals("Livre") || certification.equals("L")) return "L";
        
        // Extrai apenas os dígitos da string
        String numbers = certification.replaceAll("[^0-9]", "");
        return numbers.isEmpty() ? null : numbers;
    }
}