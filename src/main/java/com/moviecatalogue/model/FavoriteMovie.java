package com.moviecatalogue.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class FavoriteMovie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer movieId;
    private String title;
    private String overview;
    private String releaseDate;
    private String posterPath;
}
