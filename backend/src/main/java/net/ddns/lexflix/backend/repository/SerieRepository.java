package net.ddns.lexflix.backend.repository;

import net.ddns.lexflix.backend.entity.Serie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SerieRepository extends JpaRepository<Serie, Long> {

    Optional<Serie> findByTmdbId(Integer tmdbId);

}
