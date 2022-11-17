package mapper;

import domain.Size;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class SizeRowMapper implements RowMapper {
    @Override
    public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
        return Size.builder()
                .maxPages((Integer) rs.getObject("max_pages"))
                .minPages((Integer) rs.getObject("min_pages"))
                .id(rs.getLong("id"))
                .title(rs.getString("title"))
                .build();
    }

}
