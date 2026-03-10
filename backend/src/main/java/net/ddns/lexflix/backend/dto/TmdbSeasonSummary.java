package net.ddns.lexflix.backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TmdbSeasonSummary {
    private Integer id;

    private String name;

    private String poster_path;

    private String air_date;

    private Integer season_number;

    private Integer episode_count;
}
