package service;

import domain.Author;
import domain.Book;
import domain.Genre;
import exception.InvalidQueryException;
import mapper.BookRowMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import repository.BookRepository;
import services.BookServiceImpl;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookServiceImpl bookService;

    private static final Author AUTHOR_1 = Author.builder().id(1L).firstName("Wendell").lastName("Stackhouse").build();
    private static final Author AUTHOR_2 = Author.builder().id(2L).firstName("Tim").lastName("Horton").build();
    private static final Genre GENRE_1 = Genre.builder().id(1L).title("Fiction").build();
    private static final Genre GENRE_2 = Genre.builder().id(1L).title("Comedy").build();

    private static final Book BOOK_1 = Book.builder().genre(GENRE_1).author(AUTHOR_1).yearPublished(1999).pages(100).title("Good Life").rating(2.4F).id(1L).build();

    private static final Book BOOK_2 = Book.builder().genre(GENRE_2).author(AUTHOR_2).yearPublished(2001).pages(100).title("Atomic Habits").rating(3.0F).id(2L).build();


    @Test
    void getAllBooks_withNoFilterCondition_expectAllDataSuccessfullyRetrieved() {
        List<Book> bookList = List.of(BOOK_1, BOOK_2);
        when(bookRepository.findAllBooksByFilter(anyString(), any(BookRowMapper.class))).thenReturn(bookList);
        MultiValueMap<String, String> multiValueMap =  new LinkedMultiValueMap<>();

        List<Book> actualBookList = bookService.getBooks(multiValueMap);

        assertEquals(bookList.size(), actualBookList.size());
    }


    @Test
    void getAllBooks_withAuthorFilterCondition_expectAllDataSuccessfullyRetrieved() {
        List<Book> bookList = List.of(BOOK_1);

        Author author1 = Author.builder().id(1L).firstName("Wendell").lastName("Stackhouse").build();
        Genre genre1 = Genre.builder().id(1L).title("Fiction").build();
        List<Book> expectedBookList = List.of(Book.builder().genre(genre1).author(author1).yearPublished(1999)
                .pages(100).title("Good Life").rating(2.4F).id(1L).build());

        MultiValueMap<String, String> multiValueMap =  new LinkedMultiValueMap<>();
        ArrayList authorIds = new ArrayList<>();
        authorIds.add(1);
        multiValueMap.put("authors", authorIds);

        when(bookRepository.findAllBooksByFilter(anyString(), any(BookRowMapper.class))).thenReturn(bookList);


        List<Book> actualBookList = bookService.getBooks(multiValueMap);

        assertEquals(expectedBookList, actualBookList);
    }

    @Test
    void getAllBooks_withAInvalidInput_expectBadRequestException() {

        MultiValueMap<String, String> multiValueMap =  new LinkedMultiValueMap<>();
        ArrayList authorIds = new ArrayList<>();
        authorIds.add("author");
        multiValueMap.put("authors", authorIds);

        InvalidQueryException exception = assertThrows(
                InvalidQueryException.class, () -> {
                    bookService.getBooks(multiValueMap);
                });

      assertEquals("Invalid query parameter. Enter only numerical values for authors", exception.getMessage());
    }




}
