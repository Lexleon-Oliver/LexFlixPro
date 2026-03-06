package net.ddns.lexflix.backend.dto;

import lombok.Data;
import net.ddns.lexflix.backend.enums.MyVote;

@Data
public class ImportMovieRequest {
    private MyVote myVote;
    private String midiaPath;
}
