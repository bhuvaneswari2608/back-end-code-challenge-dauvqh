package mapper;

import domain.Era;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class EraRowMapper implements RowMapper {
    @Override
    public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
        return Era.builder()
                .maxYear((Integer) rs.getObject("max_year"))
                .minYear((Integer) rs.getObject("min_year"))
                .id(rs.getLong("id"))
                .title(rs.getString("title"))
                .build();
    }

}
