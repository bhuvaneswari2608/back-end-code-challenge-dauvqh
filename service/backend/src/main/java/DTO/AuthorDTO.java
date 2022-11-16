package DTO;

import domain.Author;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class AuthorDTO {

    private Long id;

    private String firstName;

    private String lastName;


    public static AuthorDTO mapAuthorDTO(Author author) {
        return AuthorDTO.builder()
                .id(author.getId())
                .firstName(author.getFirstName())
                .lastName(author.getLastName())
                .build();
    }

}
