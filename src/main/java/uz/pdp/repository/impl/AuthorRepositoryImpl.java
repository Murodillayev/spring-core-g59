package uz.pdp.repository.impl;

import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;
import uz.pdp.model.Author;
import uz.pdp.repository.AuthorRepository;
import uz.pdp.repository.impl.rowmappers.AuthorRowMapper;

import java.util.List;
import java.util.Optional;

@Component
//@Primary
public class AuthorRepositoryImpl implements AuthorRepository {

    private final JdbcTemplate jdbcTemplate;
    private final AuthorRowMapper rowMapper;

    public AuthorRepositoryImpl(JdbcTemplate jdbcTemplate, AuthorRowMapper rowMapper) {
        this.jdbcTemplate = jdbcTemplate;
        this.rowMapper = rowMapper;
    }

    @Override
    public List<Author> findAll() {
        String sql = """
                select a.*
                from author a
                where a.deleted = false
                order by a.full_name 
                """;

        return jdbcTemplate.query(sql, rowMapper);
    }

    @Override
    public Optional<Author> findById(String id) {
        String sql = """
                select a.* 
                from author a 
                where not a.deleted 
                  and a.id = ?""";

        try {
            Author author = jdbcTemplate.queryForObject(sql, rowMapper, id);
            return Optional.of(author);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public Author save(Author author) {
        Optional<Author> byId = findById(author.getId());

        String sql = byId.isEmpty() ?
                """
                        insert into author ( full_name, deleted, id) 
                        values (?, ?, ?)
                        """
                :
                """
                        update author
                        set full_name = ?, deleted = ?
                        where id = ?;
                        """;

        jdbcTemplate.update(sql, author.getFullName(), author.getDeleted(), author.getId());
        return author;
    }

    @Override
    public void delete(Author author) {
        author.setDeleted(true);
        save(author);
    }


    public RowMapper<Author> getRowMapper() {
        return (rs, rowNum) -> {
            Author author = new Author();
            author.setId(rs.getString("id"));
            author.setFullName(rs.getString("full_name"));
            author.setDeleted(rs.getBoolean("deleted"));
            return author;
        };
    }
}
