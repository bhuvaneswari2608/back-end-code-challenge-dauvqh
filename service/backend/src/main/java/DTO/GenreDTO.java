package DTO;

import domain.Genre;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class GenreDTO {
    private Long id;

    private String title;

    public static GenreDTO mapGenreDTO(Genre genre) {
        return GenreDTO.builder()
                .id(genre.getId())
                .title(genre.getTitle())
                .build();
    }
}
