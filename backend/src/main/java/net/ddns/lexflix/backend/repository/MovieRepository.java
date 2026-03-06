package net.ddns.lexflix.backend.repository;

import net.ddns.lexflix.backend.entity.Movie;
import net.ddns.lexflix.backend.projection.MoviePosterProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {
    Optional<Movie> findByTmdbId(Integer tmdbId);
    
    // Método findAllBy com paginação
    @Query(
        value = "SELECT m.id as id, m.posterPath as posterPath FROM Movie m",
        countQuery = "SELECT COUNT(m) FROM Movie m"
    )
    Page<MoviePosterProjection> findAllBy(Pageable pageable);
    
    // Método findCarouselByGenre
    @Query(
        value = """
            SELECT DISTINCT m.id as id, m.posterPath as posterPath
            FROM Movie m
            JOIN m.genres g
            WHERE g.id = :genreId
            ORDER BY m.id DESC
        """,
        countQuery = """
            SELECT COUNT(DISTINCT m.id)
            FROM Movie m
            JOIN m.genres g
            WHERE g.id = :genreId
        """
    )
    Page<MoviePosterProjection> findCarouselByGenre(
            @Param("genreId") Integer genreId,
            Pageable pageable
    );

    // Método findRecentPopularMovies - busca filmes lançados nos últimos 2 anos, ordenados por popularidade
    @Query(
        value = "SELECT m.id as id, m.posterPath as posterPath, m.releaseDate as releaseDate " +
               "FROM Movie m " +
               "WHERE m.releaseDate >= :twoYearsAgo " +
               "ORDER BY m.popularity DESC",
        countQuery = "SELECT COUNT(m) FROM Movie m WHERE m.releaseDate >= :twoYearsAgo"
    )
    Page<MoviePosterProjection> findRecentPopularMovies(
        @Param("twoYearsAgo") LocalDate twoYearsAgo,
        Pageable pageable
    );

    // Método findLatestAddedMovies - busca os filmes mais recentemente adicionados, ordenados por id decrescente
    @Query(
        value = "SELECT m.id as id, m.posterPath as posterPath " +
               "FROM Movie m " +
               "ORDER BY m.id DESC",
        countQuery = "SELECT COUNT(m) FROM Movie m"
    )
    Page<MoviePosterProjection> findLatestAddedMovies(Pageable pageable);

    @Query(
        value = """
            SELECT m.id as id, m.posterPath as posterPath
            FROM Movie m
            WHERE 
                LOWER(m.title) LIKE LOWER(CONCAT('%', :term, '%'))
                OR
                LOWER(m.originalTitle) LIKE LOWER(CONCAT('%', :term, '%'))
            ORDER BY m.popularity DESC
        """,
        countQuery = """
            SELECT COUNT(m)
            FROM Movie m
            WHERE 
                LOWER(m.title) LIKE LOWER(CONCAT('%', :term, '%'))
                OR
                LOWER(m.originalTitle) LIKE LOWER(CONCAT('%', :term, '%'))
        """
    )
    Page<MoviePosterProjection> searchByTitle(
            @Param("term") String term,
            Pageable pageable
    );
}
