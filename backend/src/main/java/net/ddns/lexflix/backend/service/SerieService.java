package net.ddns.lexflix.backend.service;

import lombok.RequiredArgsConstructor;
import net.ddns.lexflix.backend.dto.*;
import net.ddns.lexflix.backend.entity.Episode;
import net.ddns.lexflix.backend.entity.Season;
import net.ddns.lexflix.backend.entity.Serie;
import net.ddns.lexflix.backend.model.TmdbClient;
import net.ddns.lexflix.backend.repository.SerieRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SerieService {
    private final TmdbClient tmdbClient;
    private final SerieRepository serieRepository;

    @Value("${tmdb.api.key}")
    private String apiKey;

    public Serie importSerieFromTmdb(Integer tmdbId) {

        TmdbTvResponse response =
                tmdbClient.getTvById(tmdbId, apiKey, "pt-BR");

        TmdbContentRatingsResponse ratings =
                tmdbClient.getTvContentRatings(tmdbId, apiKey);

        Serie serie = new Serie();

        serie.setTmdbId(response.getId());
        serie.setTitle(response.getName());
        serie.setOriginalTitle(response.getOriginal_name());
        serie.setOverview(response.getOverview());
        serie.setPosterPath(response.getPoster_path());
        serie.setBackdropPath(response.getBackdrop_path());
        serie.setFirstAirDate(
                parseDate(response.getFirst_air_date())
        );
        serie.setStatus(response.getStatus());
        serie.setVoteAverage(response.getVote_average());
        serie.setVoteCount(response.getVote_count());
        serie.setPopularity(response.getPopularity());
        serie.setNumberOfSeasons(response.getNumber_of_seasons());
        serie.setNumberOfEpisodes(response.getNumber_of_episodes());
        serie.setTagline(response.getTagline());

        // CERTIFICATION BR
        String certification = ratings.getResults()
                .stream()
                .filter(r -> "BR".equals(r.getIso31661()))
                .map(ContentRating::getRating)
                .findFirst()
                .orElse(null);

        serie.setCertification(certification);

        // SEASONS
        response.getSeasons().stream()
                .filter(s -> s.getSeason_number() != 0)
                .forEach(s -> {

            Season season = new Season();

            season.setTmdbId(s.getId());
            season.setSeasonNumber(s.getSeason_number());
            season.setEpisodeCount(s.getEpisode_count());
            season.setName(s.getName());
            season.setPosterPath(s.getPoster_path());
            season.setAirDate(parseDate(s.getAir_date()));

            season.setSerie(serie);

            // BUSCAR EPISODIOS DA TEMPORADA
            TmdbSeasonResponse seasonResponse =
                    tmdbClient.getSeason(tmdbId, s.getSeason_number(), apiKey, "pt-BR");

            seasonResponse.getEpisodes().forEach(e -> {

                Episode episode = new Episode();

                episode.setTmdbId(e.getId());
                episode.setEpisodeNumber(e.getEpisodeNumber());
                episode.setName(e.getName());
                episode.setOverview(e.getOverview());
                episode.setAirDate(parseDate(e.getAirDate()));
                episode.setRuntime(e.getRuntime());
                episode.setStillPath(e.getStillPath());

                episode.setSeason(season);
                String path = buildEpisodePath(
                        serie.getOriginalTitle(),
                        season.getSeasonNumber(),
                        e.getEpisodeNumber()
                );

                episode.setVideoPath(path);

                season.getEpisodes().add(episode);

            });


            serie.getSeasons().add(season);

        });

        return serieRepository.save(serie);
    }

    public List<SerieDTO> listSeries() {
        return serieRepository
                .findAll(Sort.by(Sort.Direction.DESC, "popularity"))
                .stream()
                .map(SerieDTO::new)
                .toList();
    }

    public Serie getSerieById(Long id) {
        return serieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Série não encontrada"));
    }

    public void deleteSerie(Long id) {

        Serie serie = serieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Série não encontrada"));

        serieRepository.delete(serie);
    }

    private LocalDate parseDate(String date) {

        if (date == null || date.isBlank())
            return null;

        return LocalDate.parse(date);
    }

    private String buildEpisodePath(String serieName, int seasonNumber, int episodeNumber) {

        return "/series/"
                + serieName
                + "/"
                + seasonNumber
                + " Temporada/Episódio "
                + String.format("%02d", episodeNumber)
                + ".mp4";
    }

}
