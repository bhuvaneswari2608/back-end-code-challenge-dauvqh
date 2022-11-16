package services;

import domain.Author;
import mapper.AuthorRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repository.AuthorRepository;

import java.util.List;

@Service
public class AuthorServiceImpl implements AuthorService {

    private static final String QUERY = "select * from author";

    @Autowired
    private AuthorRepository authorRepository;


    @Override
    public List<Author> getAllAuthor() {
        return authorRepository.findAllAuthors(QUERY, new AuthorRowMapper());
    }

}
