package domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class Era {
    private Long id;

    private String title;

    @JsonProperty("min_year")
    private Integer minYear;

    @JsonProperty("max_year")
    private Integer maxYear;

}
