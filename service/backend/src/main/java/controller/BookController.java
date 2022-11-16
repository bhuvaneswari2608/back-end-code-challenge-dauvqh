package controller;

import DTO.BookDTO;
import domain.Book;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.web.bind.annotation.*;
import services.BookService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {

    @Autowired
    private BookService bookService;


    @GetMapping()
    public ResponseEntity<List<BookDTO>> getBooks(@RequestParam LinkedMultiValueMap<String, String> multiValueMap) {
        List<BookDTO> bookDTOS = bookService.getBooks(multiValueMap).stream().map(BookDTO::mapBookDTO).collect(Collectors.toList());

        return new ResponseEntity<>(bookDTOS, HttpStatus.OK);
    }

}
