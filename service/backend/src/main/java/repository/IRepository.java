package repository;

import org.springframework.jdbc.core.RowMapper;

import java.util.List;

public interface IRepository<T> {
    List<T> findAll(String query, RowMapper<T> rowMapper);
}
