package com.school.attendance.user;

import com.school.attendance.auth.AuthRepository;
import com.school.attendance.auth.model.Users;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepository {

    private final JdbcTemplate jdbcTemplate;

    public UserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Users findById(Integer id) {
        String sql = """
            SELECT * FROM users WHERE id = ?
            """;

        List<Users> users = jdbcTemplate.query(sql, new AuthRepository.UserRowMapper(), id);

        if (users.isEmpty()) {
            return null;
        }
        return users.getFirst();
    }



}
