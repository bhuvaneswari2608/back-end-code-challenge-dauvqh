package DTO;

import domain.Size;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Setter
@Builder
@Getter
public class SizeDTO {

    private Long id;

    private String title;

    private Integer minPages;

    private Integer maxPages;

    public static SizeDTO mapSizeDTO(Size size) {
        return SizeDTO.builder()
                .id(size.getId())
                .maxPages(size.getMaxPages())
                .minPages(size.getMinPages())
                .title(size.getTitle())
                .build();
    }


}
