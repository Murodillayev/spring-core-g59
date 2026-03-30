package uz.pdp.repository.impl.rowmappers;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;
import uz.pdp.model.AuthUser;
import uz.pdp.model.enums.AuthRole;

import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class AuthUserRowMapper implements RowMapper<AuthUser> {
    @Override
    public AuthUser mapRow(ResultSet rs, int rowNum) throws SQLException {
        AuthUser authUser = new AuthUser();
        authUser.setId(rs.getString("id"));
        authUser.setUsername(rs.getString("username"));
        authUser.setPassword(rs.getString("password"));
        authUser.setFullName(rs.getString("full_name"));
        authUser.setPhone(rs.getString("phone"));
        authUser.setRole(AuthRole.valueOf(rs.getString("role")));
        return authUser;
    }
}
