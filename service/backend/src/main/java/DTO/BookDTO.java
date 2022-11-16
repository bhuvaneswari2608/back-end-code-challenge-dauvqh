package DTO;

import domain.Book;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class BookDTO {
    private Long id;
    private String title;
    private Integer yearPublished;
    private Float rating;
    private Integer pages;
    private AuthorDTO author;
    private GenreDTO genre;


    public static BookDTO mapBookDTO(Book book) {
        return BookDTO.builder()
                .id(book.getId())
                .title(book.getTitle())
                .yearPublished(book.getYearPublished())
                .rating(book.getRating())
                .pages(book.getPages())
                .author(AuthorDTO.builder()
                        .id(book.getAuthor().getId())
                        .firstName(book.getAuthor().getFirstName())
                        .lastName(book.getAuthor().getLastName())
                        .build())
                .genre(GenreDTO.builder()
                        .id(book.getGenre().getId())
                        .title(book.getGenre().getTitle())
                        .build())
                .build();
    }

}
