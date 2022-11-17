package repository;

import domain.Author;
import mapper.AuthorRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorRepositoryImpl implements AuthorRepository{

    @Autowired
    IRepository repository;

    @Override
    public List<Author> findAllAuthors(String query, AuthorRowMapper authorRowMapper) {
        return repository.findAll(query, authorRowMapper);
    }
}
