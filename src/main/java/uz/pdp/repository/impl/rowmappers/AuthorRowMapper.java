package uz.pdp.repository.impl.rowmappers;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;
import uz.pdp.model.Author;

import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class AuthorRowMapper implements RowMapper<Author> {

    @Override
    public Author mapRow(ResultSet rs, int rowNum) throws SQLException {
        Author author = new Author();
        author.setId(rs.getString("id"));
        author.setFullName(rs.getString("full_name"));
        author.setDeleted(rs.getBoolean("deleted"));
        return author;
    }
}
