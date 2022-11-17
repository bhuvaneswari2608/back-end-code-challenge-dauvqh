package DTO;

import domain.Genre;
import lombok.Getter;
import lombok.Setter;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@Builder
@EqualsAndHashCode
@RequiredArgsConstructor
@AllArgsConstructor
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
