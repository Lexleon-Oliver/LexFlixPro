package net.ddns.lexflix.backend.dto;

import net.ddns.lexflix.backend.entity.Genre;

public class GenreDTO {
    public Integer id;
    public String name;

    public static GenreDTO fromEntity(Genre genre) {
        GenreDTO dto = new GenreDTO();
        dto.id = genre.getId();
        dto.name = genre.getName();
        return dto;
    }
}
