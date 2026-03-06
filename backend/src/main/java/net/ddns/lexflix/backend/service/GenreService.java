package net.ddns.lexflix.backend.service;

import net.ddns.lexflix.backend.dto.GenreDTO;
import net.ddns.lexflix.backend.entity.Genre;
import net.ddns.lexflix.backend.repository.GenreRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class GenreService {
    private final GenreRepository genreRepository;

    public GenreService(GenreRepository genreRepository) {
        this.genreRepository = genreRepository;
    }

    public List<Genre> sincronizarGenres(List<GenreDTO> genreDTOs) {
        List<Genre> finalGenres = new ArrayList<>();
        for (GenreDTO genreDTO : genreDTOs) {
            Genre genre = genreRepository.findById(genreDTO.id).orElseGet(()->{
                Genre newGenre = new Genre();
                newGenre.setId(genreDTO.id);
                newGenre.setName(genreDTO.name);
                return genreRepository.save(newGenre);
            });
            finalGenres.add(genre);
        }
        return finalGenres;
    }
}
