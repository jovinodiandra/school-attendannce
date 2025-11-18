package com.school.attendance.auth;

import com.school.attendance.auth.model.Users;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.List;

@Repository
public class AuthRepository {
    private final JdbcTemplate jdbcTemplate;

    public AuthRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int register(Users user) {
        String sql = """
                INSERT INTO users(username, email, password, role, created_at, updated_at, is_deleted)
                 VALUES (?,?,?,?,?,?,?)
                """;
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getRole());
            ps.setTimestamp(5, user.getCreatedAt());
            ps.setTimestamp(6, user.getUpdatedAt());
            ps.setInt(7, user.getIsDeleted());
            return ps;
        }, keyHolder);
        Number key = keyHolder.getKey();
        if (key != null) {
            user.setId(key.intValue());
            return 1;
        }
        return 0;
    }

    public Users findByEmail(String email) {
        String sql = """
                SELECT * FROM users WHERE email = ?
                """;
        List<Users> user = jdbcTemplate.query(sql, new Object[]{email}, new UserRowMapper());
        if (user.isEmpty()) {
            return null;
        }
        return user.getFirst();
    }

    public Users findByUsername(String username) {
        String sql = """
                SELECT * FROM users WHERE username =?
                """;
        List<Users> users = jdbcTemplate.query(sql, new Object[]{username}, new UserRowMapper());
        if (users.isEmpty()) {
            return null;
        }
        return users.getFirst();

    }

    public static class UserRowMapper implements RowMapper<Users> {
        @Override
        public Users mapRow(ResultSet rs, int rowNum) throws SQLException {
            Users users = new Users();
            users.setId(rs.getInt("id"));
            users.setUsername(rs.getString("username"));
            users.setEmail(rs.getString("email"));
            users.setPassword(rs.getString("password"));
            users.setRole(rs.getString("role"));
            users.setCreatedAt(rs.getTimestamp("created_at"));
            users.setUpdatedAt(rs.getTimestamp("updated_at"));
            users.setIsDeleted(rs.getInt("is_deleted"));
            return users;
        }
    }

}
