package net.ddns.lexflix.backend.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "episodes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Episode {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer tmdbId;

    private Integer episodeNumber;

    private String name;

    @Column(columnDefinition = "TEXT")
    private String overview;

    private LocalDate airDate;

    private Integer runtime;

    private String stillPath;

    private String videoPath; // caminho do arquivo

    @ManyToOne
    @JoinColumn(name = "season_id")
    @JsonBackReference
    private Season season;

}
