package com.school.attendance.teacher;

import com.school.attendance.teacher.model.Teacher;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.Statement;

@Repository
public class TeacherRepository {

    private final JdbcTemplate jdbcTemplate;

    public TeacherRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int addTeacher(Teacher teacher){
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
        if (key != null){
            teacher.setId(key.intValue());
            return 1;
        }
        return 0;
    }

}
