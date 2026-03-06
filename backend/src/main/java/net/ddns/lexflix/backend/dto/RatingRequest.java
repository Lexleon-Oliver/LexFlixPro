package net.ddns.lexflix.backend.dto;
import net.ddns.lexflix.backend.enums.MyVote;

public record RatingRequest(
        MyVote rating
) {

}
