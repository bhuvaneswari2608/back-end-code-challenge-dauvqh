package repository;

import domain.*;

import mapper.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DataBaseDriverRepository implements BookRepository, AuthorRepository, GenreRepository, EraRepository, SizeRepository{
    @Autowired
    JdbcTemplate jdbcTemplate;

    @Override
    public List<Book> findAllBooksByFilter(String query, BookRowMapper bookRowMapper) {
        return  jdbcTemplate.query(query, bookRowMapper);
    }

    @Override
    public List<Author> findAllAuthors(String query, AuthorRowMapper authorRowMapper) {
        return jdbcTemplate.query(query, authorRowMapper);
    }

    @Override
    public List<Genre> findAllGenre(String query, GenreRowMapper genreRowMapper) {
        return jdbcTemplate.query(query, genreRowMapper);
    }

    @Override
    public List<Era> findAllEra(String query, EraRowMapper eraRowMapper) {
        return jdbcTemplate.query(query, eraRowMapper);
    }

    @Override
    public List<Size> findAllSize(String query, SizeRowMapper sizeRowMapper) {
        return jdbcTemplate.query(query, sizeRowMapper);
    }
}
