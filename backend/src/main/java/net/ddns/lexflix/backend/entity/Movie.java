package net.ddns.lexflix.backend.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

import lombok.*;
import net.ddns.lexflix.backend.enums.MyVote;

@Entity
@Table(name = "movies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ID do TMDB
    @Column(unique = true, nullable = false)
    private Integer tmdbId;

    private String imdbId;

    @Column(nullable = false)
    private String title;

    private String originalTitle;

    @Column(columnDefinition = "TEXT")
    private String overview;

    private String tagline;

    private LocalDate releaseDate;

    private Integer runtime;

    private String status;

    private String posterPath;

    private String backdropPath;

    private Double voteAverage;

    private Integer voteCount;

    private Double popularity;

    @Column(length = 5)
    private String certification;

    @Enumerated(EnumType.STRING)
    private MyVote myVote;

    private String midiaPath;
    @ManyToMany
    @JoinTable(
            name = "movie_genres",
            joinColumns = @JoinColumn(name = "movie_id"),
            inverseJoinColumns = @JoinColumn(name = "genre_id")
    )
    private List<Genre> genres;

}
