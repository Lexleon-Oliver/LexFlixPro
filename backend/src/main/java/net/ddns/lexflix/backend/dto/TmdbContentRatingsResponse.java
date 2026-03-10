package net.ddns.lexflix.backend.dto;

import java.util.List;

public class TmdbContentRatingsResponse {

    private Integer id;
    private List<ContentRating> results;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public List<ContentRating> getResults() {
        return results;
    }

    public void setResults(List<ContentRating> results) {
        this.results = results;
    }

}
