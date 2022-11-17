package integration;

import DTO.AuthorDTO;
import DTO.BookDTO;
import DTO.GenreDTO;
import com.books.Main;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import controller.BookController;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;


import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@ContextConfiguration(classes={Main.class})
@TestPropertySource(locations = "classpath:application-test.properties")
public class BookIntegrationTest {

    private MockMvc mockMvc;

    @Autowired
    private BookController bookController;

    @Autowired
    JdbcTemplate template;

    @BeforeEach
    public void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(bookController).build();
    }


    @Test
    public void getAllBooks_byAuthorId_expectListOfBooks() throws Exception {

        final AuthorDTO authorDTO = AuthorDTO.builder().id(1L).firstName("Wendell").lastName("Stackhouse").build();
        final GenreDTO genreDTO = GenreDTO.builder().id(1L).title("Young Adult").build();
        final BookDTO bookDTO = BookDTO.builder().genre(genreDTO).author(authorDTO)
                .yearPublished(1972).pages(169).title("Alanna Saves the Day").rating(1.62F).id(1L).build();

        final ObjectMapper objectMapper = new ObjectMapper();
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

    @BeforeEach
    private void setUpDbInHq() {
        template.execute("CREATE TABLE genre ( id INTEGER NOT NULL PRIMARY KEY, title TEXT NOT NULL)");

        template.execute("CREATE TABLE author ( id INTEGER NOT NULL PRIMARY KEY, first_name TEXT NOT NULL, last_name TEXT NOT NULL )");

        template.execute("CREATE TABLE book (id INTEGER NOT NULL PRIMARY KEY, title TEXT NOT NULL,year_published SMALLINT NOT NULL," +
                "rating NUMERIC(3, 2) NOT NULL, pages SMALLINT NOT NULL, genre_id INTEGER REFERENCES genre(id),\n" +
                "  author_id INTEGER REFERENCES author(id))");

        template.execute("INSERT INTO genre (id, title) VALUES (1, 'Young Adult')");
        template.execute("INSERT INTO author (id, first_name, last_name) VALUES (1, 'Wendell', 'Stackhouse')");
        template.execute("INSERT INTO book (id, title, year_published, rating, pages, genre_id, author_id) VALUES (1, 'Alanna Saves the Day', 1972, 1.62, 169, 1, 1)");

    }

    @AfterEach
    private void destroyDB() throws Exception {
        template.execute("drop table book");
        template.execute("drop table author");
        template.execute("drop table genre");
    }

}
