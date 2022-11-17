package repository;

import domain.Era;
import mapper.EraRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EraRepositoryImpl implements EraRepository {

    @Autowired
    IRepository repository;
    @Override
    public List<Era> findAllEra(String query, EraRowMapper eraRowMapper) {
        return  repository.findAll(query, eraRowMapper);
    }
}
