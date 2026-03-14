package uz.pdp.repository.impl;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import uz.pdp.model.Author;
import uz.pdp.model.Book;
import uz.pdp.repository.BookRepository;
import uz.pdp.repository.impl.rowmappers.AuthorRowMapper;
import uz.pdp.validator.AuthorValidator;

import java.util.List;
import java.util.Optional;

@Repository
public class BookRepositoryImpl implements BookRepository {
    private final JdbcTemplate jdbcTemplate;
    private final AuthorValidator authorValidator;

    public BookRepositoryImpl(JdbcTemplate jdbcTemplate, AuthorValidator authorValidator) {
        this.jdbcTemplate = jdbcTemplate;
        this.authorValidator = authorValidator;
    }

    @Override
    public List<Book> findAll() {
        String sql = """
                select a.*
                from book a
                where a.deleted = false
                order by a.created_at desc
                """;

        return jdbcTemplate.query(sql, getRowMapper());
    }

    @Override
    public Optional<Book> findById(String id) {
        String sql = """
                select a.*
                from book a 
                where not a.deleted 
                  and a.id = ?""";

        try {
            Book book = jdbcTemplate.queryForObject(sql, getRowMapper(), id);
            return Optional.of(book);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public Book save(Book book) {
        return null;
    }

    @Override
    public void delete(Book book) {
        book.setDeleted(true);
        save(book);
    }


    public RowMapper<Book> getRowMapper() {
        return (rs, rowNum) -> {
            Book book = new Book();
            book.setId(rs.getString("id"));
            book.setName(rs.getString("name"));
            book.setImgUrl(rs.getString("img_url"));
            String authorId = rs.getString("author_id");
            book.setAuthor(authorValidator.existAndGet(authorId));
            book.setPage(rs.getInt("page"));
            book.setDescription(rs.getString("description"));
            book.setPublishYear(rs.getInt("publish_year"));
            return book;
        };
    }
}
