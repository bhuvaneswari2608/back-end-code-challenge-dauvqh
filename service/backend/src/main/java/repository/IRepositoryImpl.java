package repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class IRepositoryImpl implements IRepository {

    @Autowired
    JdbcTemplate jdbcTemplate;

    @Override
    public List findAll(String query, RowMapper rowMapper) {
        return jdbcTemplate.query(query, rowMapper);
    }
}
