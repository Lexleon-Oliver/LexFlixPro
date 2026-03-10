package net.ddns.lexflix.backend.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
public class TmdbSeasonResponse {

        private Integer id;

        private String name;

        @JsonProperty("season_number")
        private Integer seasonNumber;

        @JsonProperty("air_date")
        private String airDate;

        @JsonProperty("poster_path")
        private String posterPath;

        @JsonProperty("episodes")
        private List<TmdbEpisodeResponse> episodes;

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }

        public Integer getSeasonNumber() {
            return seasonNumber;
        }

        public void setSeasonNumber(Integer seasonNumber) {
            this.seasonNumber = seasonNumber;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getAirDate() {
            return airDate;
        }

        public void setAirDate(String airDate) {
            this.airDate = airDate;
        }

        public String getPosterPath() {
            return posterPath;
        }

        public void setPosterPath(String posterPath) {
            this.posterPath = posterPath;
        }

        public List<TmdbEpisodeResponse> getEpisodes() {
            return episodes;
        }

        public void setEpisodes(List<TmdbEpisodeResponse> episodes) {
            this.episodes = episodes;
        }

    }
