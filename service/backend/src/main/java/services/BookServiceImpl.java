package services;

import domain.Book;
import exception.InvalidQueryException;
import mapper.BookRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.MultiValueMap;
import repository.BookRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookServiceImpl implements BookService {


    private static final Integer MIN_PAGE_VALUE = 1;
    private static final Integer MAX_PAGE_VALUE = 10000;

    private static final Integer MIN_YEAR_VALUE = 1800;

    private static final Integer MAX_YEAR_VALUE = 2100;

    private static final String MIN_PAGES = "min-pages";
    private static final String MAX_PAGES = "max-pages";
    private static final String MIN_YEAR = "min-year";
    private static final String MAX_YEAR = "max-year";

    private static final String AUTHORS = "authors";

    private static final String GENRES = "genres";

    private static final String LIMIT = "limit";
    private static final String INVALID_PAGE_YEAR_NUMBER = "Invalid query parameter.Enter a valid number for %s.The range is between %d and %d";
    private static final String INVALID_AUTHOR_GENRE = "Invalid query parameter. Enter only numerical values for %s";
    private static final String INVALID_NUMBER_FORMAT = "Invalid query parameter. Enter only numeric values for %s. Allowed range is between %d and %d";

    private static final String SQUARE_BRACKETS_OPEN_PATTERN = "\\[";

    private static final String SQUARE_BRACKETS_CLOSE_PATTERN = "\\]";

    private static final String PATTERN = "((?<!^,)\\d+(,(?!$)|$))+";

    private static final String BASE_QUERY = "Select book.pages, book.rating, book.year_published, author.last_name, genre.title as genre_title ,book.id, book.title, author.first_name ,book.author_id, book.genre_id from book  " +
            "join author on book.author_id = author.id  join genre on genre.id = book.genre_id ";


    @Autowired
    BookRepository bookRepository;

    @Override
    public List<Book> getBooks(MultiValueMap<String, String> inputMap) {
        String conditionToFilter = "";
        if(inputMap != null || !inputMap.isEmpty()) {
            conditionToFilter = filter(inputMap);
        }
        return bookRepository.findAllBooksByFilter(BASE_QUERY + conditionToFilter, new BookRowMapper());
    }



    private String filter(MultiValueMap<String, String> inputMap) {

        String authors = inputMap.containsKey(AUTHORS) ? validateAuthorOrGenre(inputMap.get(AUTHORS).toString(), AUTHORS) : null;
        String genres =  inputMap.containsKey(GENRES) ? validateAuthorOrGenre(inputMap.get(GENRES).toString(), GENRES) : null;
        Integer minPage = inputMap.containsKey(MIN_PAGES) ? validatePageAndYear(inputMap.get(MIN_PAGES).toString(), MIN_PAGES, MIN_PAGE_VALUE, MAX_PAGE_VALUE) : null;
        Integer maxPage = inputMap.containsKey(MAX_PAGES) ? validatePageAndYear(inputMap.get(MAX_PAGES).toString(), MAX_PAGES, MIN_PAGE_VALUE, MAX_PAGE_VALUE): null;
        Integer minYear = inputMap.containsKey(MIN_YEAR) ? validatePageAndYear(inputMap.get(MIN_YEAR).toString(), MIN_YEAR, MIN_YEAR_VALUE, MAX_YEAR_VALUE) : null;
        Integer maxYear = inputMap.containsKey(MAX_YEAR) ? validatePageAndYear(inputMap.get(MAX_YEAR).toString(), MAX_YEAR, MIN_YEAR_VALUE, MAX_YEAR_VALUE) : null;
        Integer limit = inputMap.containsKey(LIMIT) ? validateAndReturnLimit(inputMap.get(LIMIT).toString()): null;

        String limitCondition  = (limit != null) ? "limit " + limit : "" ;


        ArrayList filterCondition = new ArrayList<>();

        if (authors != null) {
            String authorCondition = "book.author_id IN (" + authors + ")";
            filterCondition.add(authorCondition);
        }

        if (genres != null) {
            String genreCondition = "book.genre_id IN (" + genres + ")";
            filterCondition.add(genreCondition);
        }

        if(minPage != null || maxPage != null) {
            filterCondition.add(buildConditionForPageAndYear(minPage, maxPage, "pages"));
        }

        if(minYear!=null || maxYear!= null) {
            filterCondition.add(buildConditionForPageAndYear(minYear, maxYear, "year_published"));
        }

        return  buildWhereCondition(filterCondition, limitCondition);

    }


    private String buildWhereCondition(ArrayList filterCondition, String limitCondition) {
        String condition = buildFilterCondition(filterCondition);

        if(! filterCondition.isEmpty()) {
            condition = "where" + condition + " ORDER BY rating desc ";
            return  condition + limitCondition;
        }

        return "ORDER BY rating desc " + limitCondition;
    }



    private Integer validatePageAndYear( String value,String field, Integer min, Integer max) {
        try {
            Integer input = Integer.parseInt(value.replaceAll(SQUARE_BRACKETS_OPEN_PATTERN, "").replaceAll(SQUARE_BRACKETS_CLOSE_PATTERN, ""));
            if(input < min || input > max) {
                throw new InvalidQueryException(String.format(INVALID_PAGE_YEAR_NUMBER, field, min, max));
            }
            return input;
        } catch(NumberFormatException e) {
            throw new InvalidQueryException(String.format(INVALID_NUMBER_FORMAT, field, min, max));
        }
    }


    private String validateAuthorOrGenre(String input, String field) {
        String value = input.replaceAll(SQUARE_BRACKETS_OPEN_PATTERN, "").replaceAll(SQUARE_BRACKETS_CLOSE_PATTERN, "");
        if(!value.matches(PATTERN)) {
            throw new InvalidQueryException(String.format(INVALID_AUTHOR_GENRE, field));
        }
        return value;
    }


    private Integer validateAndReturnLimit(String limit) {
        Integer limitValue = null;
        try {
             limitValue = Integer.parseInt(limit.replaceAll(SQUARE_BRACKETS_OPEN_PATTERN, "").replaceAll(SQUARE_BRACKETS_CLOSE_PATTERN, ""));
             if(limitValue < 1) {
                 throw new InvalidQueryException("Invalid query parameter. Minimum limit value is 1");
             }
        }
        catch(NumberFormatException e) {
            throw new InvalidQueryException("Invalid query parameter. Enter only numbers for limits", e);
        }
        return limitValue;

    }




    private String buildConditionForPageAndYear(Integer min, Integer max, String input) {
        if(min!= null && max!= null) {
            return input + " BETWEEN " + min + " AND " + max;
        } else if(min != null){
            return input + " >= "+ min;
        }
        return input + " <= "+ max;
    }



    private String buildFilterCondition(ArrayList<String> conditionSet ) {
        String filter = " ";
        int i = 0;
        for(String condition: conditionSet) {
            if(condition != null) {
                i = i+1;
                filter = filter + ((i == conditionSet.size() ) ? condition : condition + " AND ");
            }
        }
        return filter;
    }

}
