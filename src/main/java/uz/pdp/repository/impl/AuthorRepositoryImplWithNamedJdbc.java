package uz.pdp.repository.impl;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import uz.pdp.model.Author;
import uz.pdp.repository.AuthorRepository;
import uz.pdp.repository.impl.rowmappers.AuthorRowMapper;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class AuthorRepositoryImplWithNamedJdbc implements AuthorRepository {
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;
    private final AuthorRowMapper rowMapper;

    public AuthorRepositoryImplWithNamedJdbc(NamedParameterJdbcTemplate namedParameterJdbcTemplate, AuthorRowMapper rowMapper) {
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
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
        return namedParameterJdbcTemplate.query(sql, rowMapper);
    }

    @Override
    public Optional<Author> findById(String id) {
        String sql = """
                select a.*
                from author a 
                where not a.deleted 
                  and a.id = :id""";

        Map<String, String> params = Map.of("id", id);
        try {
            Author author = namedParameterJdbcTemplate.queryForObject(sql, params, rowMapper);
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
                        insert into author (id, full_name, deleted ) 
                        values (:id, :full_name, :deleted)
                        """
                :
                """
                        update author
                        set full_name = :full_name, deleted = :deleted
                        where id = :id;
                        """;

        var params = Map.of(
                "full_name", author.getFullName(),
                "id", author.getId(),
                "deleted", author.getDeleted()
        );
        namedParameterJdbcTemplate.update(sql, params);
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
