package services;

import domain.Genre;
import mapper.GenreRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repository.GenreRepository;

import java.util.List;

@Service
public class GenreServiceImpl implements GenreService {

    private static final String QUERY = "Select * from genre";

    @Autowired
    private GenreRepository genreRepository;

    @Override
    public List<Genre> getAllGenres() {
        return genreRepository.findAllGenre(QUERY, new GenreRowMapper());
    }
}
