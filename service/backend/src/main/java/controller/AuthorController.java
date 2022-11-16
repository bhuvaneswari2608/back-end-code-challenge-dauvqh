package controller;

import DTO.AuthorDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import services.AuthorService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/authors")
public class AuthorController {

    @Autowired
    private AuthorService authorService;

    @GetMapping()
    public ResponseEntity<List<AuthorDTO>> getAuthors( ) {
        List<AuthorDTO> authorDTOList = authorService.getAllAuthor().stream().map(AuthorDTO::mapAuthorDTO).collect(Collectors.toList());
        return new ResponseEntity<>(authorDTOList, HttpStatus.OK);
    }
}
