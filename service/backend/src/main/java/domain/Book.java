package domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
@EqualsAndHashCode
public class Book {
    private Long id;

    @JsonProperty("author_id")
    private Long authorId;

    private String title;

    @JsonProperty("year_published")
    private Integer yearPublished;

    private Float rating;

    private Integer pages;

    @JsonProperty("genre_id")
    private Long genreId;

    private Author author;

    private Genre genre;

}
