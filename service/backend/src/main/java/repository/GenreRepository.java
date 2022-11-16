package repository;

import domain.Genre;
import mapper.GenreRowMapper;

import java.util.List;

public interface GenreRepository {
    List<Genre> findAllGenre(String query, GenreRowMapper genreRowMapper);
}
