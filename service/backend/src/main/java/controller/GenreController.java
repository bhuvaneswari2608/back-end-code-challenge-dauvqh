package controller;

import DTO.GenreDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import services.GenreService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/genres")
public class GenreController {

    @Autowired
    private GenreService genreService;

    @GetMapping()
    public ResponseEntity<List<GenreDTO>> getGenres( ) {
        List<GenreDTO> genreDTOs = genreService.getAllGenres().stream().map(GenreDTO::mapGenreDTO).collect(Collectors.toList());
        return new ResponseEntity<>(genreDTOs, HttpStatus.OK);
    }

}
