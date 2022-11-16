package services;

import domain.Book;
import org.springframework.util.MultiValueMap;


import java.util.List;

public interface BookService {
    List<Book> getBooks(MultiValueMap<String, String> inputMap);
}
