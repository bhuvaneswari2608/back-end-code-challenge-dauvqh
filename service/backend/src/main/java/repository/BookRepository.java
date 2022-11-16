package repository;

import domain.Book;
import mapper.BookRowMapper;

import java.util.List;

public interface BookRepository {
    List<Book> findAllBooksByFilter(String query, BookRowMapper bookRowMapper);
}
