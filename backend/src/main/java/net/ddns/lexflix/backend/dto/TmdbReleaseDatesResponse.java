package net.ddns.lexflix.backend.dto;

import lombok.Data;

import java.util.List;

@Data
public class TmdbReleaseDatesResponse {

    private List<Result> results;

    @Data
    public static class Result {
        private String iso_3166_1;
        private List<ReleaseDate> release_dates;
    }

    @Data
    public static class ReleaseDate {
        private String certification;
        private Integer type;
    }
}