package net.ddns.lexflix.backend.controller;

import lombok.RequiredArgsConstructor;
import net.ddns.lexflix.backend.dto.SerieDTO;
import net.ddns.lexflix.backend.entity.Episode;
import net.ddns.lexflix.backend.entity.Serie;
import net.ddns.lexflix.backend.repository.EpisodeRepository;
import net.ddns.lexflix.backend.service.SerieService;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.support.ResourceRegion;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@RestController
@RequestMapping("/series")
@RequiredArgsConstructor
public class SerieController {
    private final SerieService serieService;
    private final EpisodeRepository episodeRepository;

    @PostMapping("/import/{tmdbId}")
    public ResponseEntity<Serie> importSerie(
            @PathVariable Integer tmdbId) {

        Serie serie = serieService.importSerieFromTmdb(tmdbId);

        return ResponseEntity.ok(serie);
    }

    @GetMapping
    public ResponseEntity<List<SerieDTO>> listSeries() {
        return ResponseEntity.ok(serieService.listSeries());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Serie> getSerieById(@PathVariable Long id) {
        return ResponseEntity.ok(serieService.getSerieById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSerie(@PathVariable Long id) {

        serieService.deleteSerie(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/episodes/{id}/stream")
    public ResponseEntity<ResourceRegion> streamEpisode(
            @PathVariable Long id,
            @RequestHeader HttpHeaders headers
    ) throws IOException {

        Episode episode = episodeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Episódio não encontrado"));

        Path basePath = Paths.get("/videos").toAbsolutePath();
        Path path = basePath.resolve(episode.getVideoPath()).normalize();

        FileSystemResource video = new FileSystemResource(path);
        long contentLength = video.contentLength();

        ResourceRegion region = resourceRegion(video, headers, contentLength);

        return ResponseEntity.status(HttpStatus.PARTIAL_CONTENT)
                .contentType(MediaTypeFactory.getMediaType(video)
                        .orElse(MediaType.APPLICATION_OCTET_STREAM))
                .body(region);
    }

    private ResourceRegion resourceRegion(
            FileSystemResource video,
            HttpHeaders headers,
            long contentLength
    ) throws IOException {

        List<HttpRange> ranges = headers.getRange();

        if (ranges.isEmpty()) {
            return new ResourceRegion(video, 0, Math.min(1024 * 1024, contentLength));
        }

        HttpRange range = ranges.get(0);
        long start = range.getRangeStart(contentLength);
        long end = range.getRangeEnd(contentLength);
        long rangeLength = Math.min(1024 * 1024, end - start + 1);

        return new ResourceRegion(video, start, rangeLength);
    }
}
