package net.ddns.lexflix.backend.dto;

import lombok.Getter;
import lombok.Setter;
import net.ddns.lexflix.backend.entity.Serie;

import java.time.LocalDate;

@Getter
@Setter
public class SerieDTO {
    private Long id;
    private String title;
    private String originalTitle;
    private String overview;
    private String posterPath;
    private String backdropPath;
    private String certification;
    private LocalDate firstAirDate;
    private Double voteAverage;
    private Integer numberOfSeasons;
    private Integer numberOfEpisodes;
    private String tagline;

    public SerieDTO() {}

    public SerieDTO(Serie serie) {
        this.id = serie.getId();
        this.title = serie.getTitle();
        this.originalTitle = serie.getOriginalTitle();
        this.overview = serie.getOverview();
        this.posterPath = serie.getPosterPath();
        this.backdropPath = serie.getBackdropPath();
        this.certification = serie.getCertification();
        this.firstAirDate = serie.getFirstAirDate();
        this.voteAverage = serie.getVoteAverage();
        this.numberOfSeasons = serie.getNumberOfSeasons();
        this.numberOfEpisodes = serie.getNumberOfEpisodes();
        this.tagline = serie.getTagline();
    }
}
