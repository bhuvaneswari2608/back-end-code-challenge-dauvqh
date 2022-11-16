package domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class Size {

    private Long id;

    private String title;

    @JsonProperty("min_pages")
    private Integer minPages;

    @JsonProperty("max_pages")
    private Integer maxPages;

}


