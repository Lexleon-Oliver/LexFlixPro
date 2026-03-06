package net.ddns.lexflix.backend.controller;

import net.ddns.lexflix.backend.dto.ImportMovieRequest;
import net.ddns.lexflix.backend.dto.MoviePosterDTO;
import net.ddns.lexflix.backend.dto.MovieResponse;
import net.ddns.lexflix.backend.dto.RatingRequest;
import net.ddns.lexflix.backend.entity.Movie;
import net.ddns.lexflix.backend.enums.MyVote;
import net.ddns.lexflix.backend.projection.MoviePosterProjection;
import net.ddns.lexflix.backend.repository.MovieRepository;
import net.ddns.lexflix.backend.service.MovieService;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.UrlResource;
import org.springframework.core.io.support.ResourceRegion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {
    private final MovieService movieService;
    private final MovieRepository movieRepository;

    public MovieController(MovieService movieService,  MovieRepository movieRepository) {
        this.movieService = movieService;
        this.movieRepository = movieRepository;
    }

    @PostMapping("/import/{id}")
    public MovieResponse importMovie(@PathVariable int id, @RequestBody ImportMovieRequest request) {
        return movieService.importMovieFromTmdb(id, request);
    }

    @GetMapping
    public List<MovieResponse> listMovies() {
        return movieService.listAll();
    }

    @GetMapping("/{id}")
    public MovieResponse getMovieById(@PathVariable Long id) {
        return movieService.getMovieById(id);
    }

    @GetMapping("/{id}/stream")
    public ResponseEntity<ResourceRegion> stream(
            @PathVariable Long id,
            @RequestHeader HttpHeaders headers
    ) throws IOException {

        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Filme não encontrado"));

        Path basePath = Paths.get("/videos").toAbsolutePath();
        Path path = basePath.resolve(movie.getMidiaPath()).normalize();

        FileSystemResource video = new FileSystemResource(path);
        long contentLength = video.contentLength();

        ResourceRegion region = resourceRegion(video, headers, contentLength);

        return ResponseEntity.status(HttpStatus.PARTIAL_CONTENT)
                .contentType(MediaTypeFactory.getMediaType(video)
                        .orElse(MediaType.APPLICATION_OCTET_STREAM))
                .body(region);
    }

    @GetMapping("/carousel")
    public Page<MoviePosterDTO> getCarouselMovies(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        return movieService.getCarouselMovies(page, size);
    }

    @GetMapping("/carousel/recent")
    public Page<MoviePosterDTO> getCarouselRecentMovies(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        return movieService.getRecentPopularMovies(page, size);
    }

    @GetMapping("/carousel/latest")
    public List<MoviePosterDTO> getLatestAddedMovies() {
        return movieService.getLatestAddedMovies();
    }

    @GetMapping("/carousel/genre")
    public Page<MoviePosterDTO> getCarouselByGenre(
            @RequestParam Integer genreId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        return movieService.getMoviesByGenre(genreId, page, size);
    }

    @GetMapping("/carousel/search")
    public Page<MoviePosterDTO> searchMovies(
            @RequestParam("query") String query,
            @PageableDefault(size = 20, sort = "popularity", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        return movieService.searchMovies(query, pageable);
    }

    @PostMapping("/{id}/rating")
    public MovieResponse avaliarFilme(
        @PathVariable Long id,
        @RequestBody RatingRequest request
    ) {
        return movieService.ratingMovie(id, request.rating());
    }

    private ResourceRegion resourceRegion(FileSystemResource video,
                                          HttpHeaders headers,
                                          long contentLength) throws IOException {

        final long chunkSize = 1024 * 1024; // 1MB

        if (headers.getRange().isEmpty()) {
            return new ResourceRegion(video, 0, Math.min(chunkSize, contentLength));
        }

        HttpRange range = headers.getRange().get(0);
        long start = range.getRangeStart(contentLength);
        long end = range.getRangeEnd(contentLength);

        long rangeLength = Math.min(chunkSize, end - start + 1);

        return new ResourceRegion(video, start, rangeLength);
    }
}
