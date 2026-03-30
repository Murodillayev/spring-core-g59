package uz.pdp.repository.impl;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import uz.pdp.model.AuthUser;
import uz.pdp.model.enums.AuthRole;
import uz.pdp.repository.AuthUserRepository;
import uz.pdp.repository.impl.rowmappers.AuthUserRowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

@Repository
public class AuthUserRepositoryImpl implements AuthUserRepository {
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;
    private final JdbcTemplate jdbcTemplate;
    private final AuthUserRowMapper authUserRowMapper;

    public AuthUserRepositoryImpl(NamedParameterJdbcTemplate namedParameterJdbcTemplate, JdbcTemplate jdbcTemplate, AuthUserRowMapper authUserRowMapper) {
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
        this.jdbcTemplate = jdbcTemplate;
        this.authUserRowMapper = authUserRowMapper;
    }

    @Override
    public Optional<AuthUser> findByUsername(String username) {
        String sql = "select * from auth_user where username = ?";
        try {
            AuthUser authUser = jdbcTemplate.queryForObject(sql, authUserRowMapper, username);
            return Optional.ofNullable(authUser);
        } catch (Exception e) {
            return Optional.empty();
        }

    }

    @Override
    public AuthUser save(AuthUser authUser) {
        Optional<AuthUser> byId = findById(authUser.getId());

        String sql = byId.isEmpty() ?
                """
                        insert into auth_user(id,
                                              full_name,
                                              username,
                                              password,
                                              phone,
                                              role,
                                              created_by,
                                              updated_by)
                        VALUES (:id,
                                :full_name,
                                :username,
                                :password,
                                :phone,
                                :role,
                                :created_by,
                                :updated_by
                                )
                        """
                :
                """
                        update auth_user
                        set full_name = :full_name,
                            username = :username,
                            password = :password,
                            phone = :phone,
                            role = :role,
                            created_by = :created_by,
                            updated_by = :updated_by,
                            deleted = :deleted
                        where id = :id;
                        """;

        HashMap<String, Object> params = new HashMap<>(
                Map.of(
                        "full_name", authUser.getFullName(),
                        "username", authUser.getUsername(),
                        "password", authUser.getPassword(),
                        "phone", authUser.getPhone(),
                        "id", authUser.getId(),
                        "role", authUser.getRole().name(),
                        "created_by", "system",
                        "updated_by", "system",
                        "deleted", authUser.getDeleted()
                ));


        namedParameterJdbcTemplate.update(sql, params);
        return findById(authUser.getId()).get();
    }

    public Optional<AuthUser> findById(String id) {
        String sql = """
                select a.* 
                from auth_user a 
                where not a.deleted 
                  and a.id = ?""";

        try {
            AuthUser authUser = jdbcTemplate.queryForObject(sql, authUserRowMapper, id);
            return Optional.of(authUser);
        } catch (Exception e) {
            return Optional.empty();
        }
    }
}
