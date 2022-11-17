package repository;

import domain.Genre;
import mapper.GenreRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GenreRepositoryImpl implements GenreRepository{

    @Autowired
    private IRepository repository;
    @Override
    public List<Genre> findAllGenre(String query, GenreRowMapper genreRowMapper) {
        return repository.findAll(query, genreRowMapper);
    }
}
