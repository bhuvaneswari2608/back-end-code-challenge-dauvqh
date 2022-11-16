package repository;

import domain.Author;
import mapper.AuthorRowMapper;

import java.util.List;

public interface AuthorRepository {
    List<Author> findAllAuthors(String query, AuthorRowMapper authorRowMapper);
}
