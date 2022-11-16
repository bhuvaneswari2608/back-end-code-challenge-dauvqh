package repository;

import domain.Size;
import mapper.SizeRowMapper;

import java.util.List;

public interface SizeRepository {
    List<Size> findAllSize(String query, SizeRowMapper sizeRowMapper);
}
