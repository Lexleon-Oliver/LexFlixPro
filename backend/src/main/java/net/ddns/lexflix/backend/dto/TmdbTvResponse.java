package net.ddns.lexflix.backend.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
public class TmdbTvResponse {
    private Integer id;

    private String name;

    private String original_name;

    private String overview;

    private String poster_path;

    private String backdrop_path;

    private String first_air_date;

    private String status;

    private String tagline;

    private Double popularity;

    private Double vote_average;

    private Integer vote_count;

    private Integer number_of_seasons;

    private Integer number_of_episodes;

    private List<TmdbSeasonSummary> seasons;
}
