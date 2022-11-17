package repository;

import domain.Size;
import mapper.SizeRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SizeRepositoryImpl implements SizeRepository{

    @Autowired
    IRepository repository;

    @Override
    public List<Size> findAllSize(String query, SizeRowMapper sizeRowMapper) {
        return repository.findAll(query, sizeRowMapper);
    }
}
