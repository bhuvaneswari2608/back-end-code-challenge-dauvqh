package DTO;

import domain.Era;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class EraDTO {
    private Long id;

    private String title;

    private Integer minYear;

    private Integer maxYear;

    public static EraDTO mapSizeDTO(Era era) {
        return EraDTO.builder()
                .id(era.getId())
                .maxYear(era.getMaxYear())
                .minYear(era.getMinYear())
                .title(era.getTitle())
                .build();
    }

}
