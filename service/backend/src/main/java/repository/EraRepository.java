package repository;

import domain.Era;
import mapper.EraRowMapper;

import java.util.List;

public interface EraRepository {
    List<Era> findAllEra(String query, EraRowMapper eraRowMapper);
}
