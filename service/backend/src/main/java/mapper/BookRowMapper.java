package mapper;

import domain.Author;
import domain.Book;
import domain.Genre;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class BookRowMapper implements RowMapper<Book> {
    @Override
    public Book mapRow(ResultSet rs, int rowNum) throws SQLException {
        return Book.builder()
                .title(rs.getString("title"))
                .yearPublished(rs.getInt("year_published"))
                .rating(rs.getFloat("rating"))
                .pages(rs.getInt("pages"))
                .id(rs.getLong("id"))
                .author(Author.builder()
                        .id(rs.getLong("author_id"))
                        .firstName(rs.getString("first_name"))
                        .lastName(rs.getString("last_name"))
                        .build())
                .genre(Genre.builder()
                        .title(rs.getString("genre_title"))
                        .id(rs.getLong("genre_id"))
                        .build())
                .build();
    }
}
