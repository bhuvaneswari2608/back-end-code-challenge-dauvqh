package controller;

import DTO.AuthorDTO;
import DTO.BookDTO;
import DTO.GenreDTO;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import domain.Author;
import domain.Book;
import domain.Genre;
import exception.InvalidQueryException;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.context.web.WebAppConfiguration;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.util.MultiValueMap;
import services.BookService;


import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@RunWith(SpringJUnit4ClassRunner.class)
@WebAppConfiguration
public class BookControllerTest {

    private static final Author AUTHOR_1 = Author.builder().id(2L).firstName("Tim").lastName("Horton").build();
    private static final Genre GENRE_1 = Genre.builder().id(1L).title("Fiction").build();

    private static final Book BOOK_1 = Book.builder().genre(GENRE_1).author(AUTHOR_1)
            .yearPublished(1999).pages(100).title("Good Life").rating(2.4F).id(1L).build();

    private MockMvc mockMvc;

    @Mock
    private BookService bookService;

    @InjectMocks
    private BookController bookController;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
        this.mockMvc = MockMvcBuilders.standaloneSetup(bookController).build();
    }

    @Test
    public void getAllBooks_withValidInput_expectListOfBookDTO() throws Exception {

        final AuthorDTO authorDTO = AuthorDTO.builder().id(2L).firstName("Tim").lastName("Horton").build();
        final GenreDTO genreDTO = GenreDTO.builder().id(1L).title("Fiction").build();
        final BookDTO bookDTO = BookDTO.builder().genre(genreDTO).author(authorDTO)
                .yearPublished(1999).pages(100).title("Good Life").rating(2.4F).id(1L).build();

        final ObjectMapper objectMapper = new ObjectMapper();

        when(bookService.getBooks(any(MultiValueMap.class))).thenReturn(List.of(BOOK_1));

        MvcResult mvcResult = mockMvc.perform(get("/api/v1/books")
                        .queryParam("authors", "1"))
                .andExpect(status().isOk())
                .andReturn();

        String responseBody = mvcResult.getResponse().getContentAsString();
        TypeReference<List<BookDTO>> mapType = new TypeReference<List<BookDTO>>() {
        };
        List<BookDTO> responseDto = objectMapper.readValue(responseBody, mapType);

        assertEquals(List.of(bookDTO), responseDto);

    }


    @Test
    public void getAllBooks_withInvalidInput_expectBadRequest() throws Exception {
        when(bookService.getBooks(any(MultiValueMap.class))).thenThrow(new InvalidQueryException(""));
        mockMvc.perform(get("/api/v1/books")
                        .queryParam("genres", "2,3")
                        .queryParam("limit", "0"))
                .andExpect(status().is4xxClientError())
                .andReturn();


    }

}


