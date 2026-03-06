package net.ddns.lexflix.backend.model;

import net.ddns.lexflix.backend.dto.TmdbMovieResponse;
import net.ddns.lexflix.backend.dto.TmdbReleaseDatesResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "tmdbClient", url = "${tmdb.api.url}")
public interface TmdbClient {
    @GetMapping("/movie/{id}")
    TmdbMovieResponse getMovieById(
            @PathVariable("id") int id,
            @RequestParam("api_key") String apiKey,
            @RequestParam("language") String language
    );

    @GetMapping("/movie/{id}/release_dates")
    TmdbReleaseDatesResponse getReleaseDates(
            @PathVariable("id") int id,
            @RequestParam("api_key") String apiKey
    );

}
