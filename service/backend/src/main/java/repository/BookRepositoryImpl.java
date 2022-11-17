package repository;

import domain.Book;
import mapper.BookRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookRepositoryImpl implements BookRepository {

    @Autowired
    IRepository repository;
    @Override
    public List<Book> findAllBooksByFilter(String query, BookRowMapper bookRowMapper) {
        return  repository.findAll(query, bookRowMapper);
    }
}
