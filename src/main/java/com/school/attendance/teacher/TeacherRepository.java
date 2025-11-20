package com.school.attendance.teacher;

import com.school.attendance.teacher.model.Teacher;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.List;

@Repository
public class TeacherRepository {

    private final JdbcTemplate jdbcTemplate;

    public TeacherRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int addTeacher(Teacher teacher) {
        String sql = """
                INSERT INTO teachers (user_id, name, subject, phone, hire_date) VALUES (?,?,?,?,?)
                """;

        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, teacher.getUserId());
            ps.setString(2, teacher.getName());
            ps.setString(3, teacher.getSubject());
            ps.setString(4, teacher.getPhone());
            ps.setDate(5, Date.valueOf(teacher.getHireDate()));
            return ps;
        }, keyHolder);
        Number key = keyHolder.getKey();
        if (key != null) {
            teacher.setId(key.intValue());
            return 1;
        }
        return 0;
    }

    public List<Teacher> findAll() {
        String sql = """
                SELECT * from teachers;
                """;
        return jdbcTemplate.query(sql, new TeacherRowMapper());
    }

    public Teacher findById(Integer id) {
        String sql = """
                SELECT * from teachers where id = ?;
                """;
        List<Teacher> teacher = jdbcTemplate.query(sql, new TeacherRowMapper(), id);
        if (teacher.isEmpty()) {
            return null;
        }
        return teacher.getFirst();
    }

    public boolean isIdExist(Integer id) {
        String sql = """
                SELECT COUNT(*) FROM teachers WHERE id = ?
                """;
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, id);
        return count != null && count > 0;
    }

    public int updateTeacher(Teacher teacher) {
        String sql = """
                UPDATE teachers SET name=?, subject=?, phone=?  WHERE id=?
                """;

        return jdbcTemplate.update(sql,
                teacher.getName(),
                teacher.getSubject(),
                teacher.getPhone(),
                teacher.getId()
        );
    }

    public int deleteTeacher(Integer id) {
        String sql = """
                DELETE from teachers where id =?
                """;

        return jdbcTemplate.update(sql, id);
    }

    static class TeacherRowMapper implements RowMapper<Teacher> {

        @Override
        public Teacher mapRow(ResultSet rs, int rowNum) throws SQLException {
            Teacher teacher = new Teacher();
            teacher.setId(rs.getInt("id"));
            teacher.setUserId(rs.getInt("user_id"));
            teacher.setName(rs.getString("name"));
            teacher.setSubject(rs.getString("subject"));
            teacher.setPhone(rs.getString("phone"));
            teacher.setHireDate(rs.getDate("hire_date").toLocalDate());
            return teacher;
        }
    }

}
