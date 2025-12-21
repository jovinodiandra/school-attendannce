package com.school.attendance.classroom;

import com.school.attendance.classroom.model.Classroom;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import static org.springframework.jdbc.core.JdbcOperationsExtensionsKt.query;

@Repository
public class ClassroomRepository {

    private final JdbcTemplate jdbcTemplate;

    public ClassroomRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int addClassroom(Classroom classroom) {
        String sql = """
                INSERT INTO classrooms(id, teacher_id, name, grade_level) VALUES(?,?,?,?)
                """;
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, classroom.getId());
            ps.setInt(2, classroom.getTeacherId());
            ps.setString(3, classroom.getName());
            ps.setInt(4, classroom.getGradeLevel());
            return ps;
        }, keyHolder);
        Number key = keyHolder.getKey();
        if (key != null) {
            classroom.setId(key.intValue());
            return 1;
        }
        return 0;
    }

    public boolean existByName(String name) {
        String sql = """
                SELECT COUNT(*) FROM classrooms WHERE name = ?
                """;
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, name);
        return count != null && count > 0;
    }

    public Classroom findById(Integer id) {
        String sql = """
                Select id, teacher_id, name, grade_level  from classrooms where id =?
                """;
        List<Classroom> classrooms = jdbcTemplate.query(sql, new ClassroomRowMapper(), id);
        if (classrooms.isEmpty()) {
            return null;
        }

        return classrooms.getFirst();
    }

    public List<Classroom> findAll(){
        String sql = """
                Select id, teacher_id, name, grade_level from classrooms
                """;
        return jdbcTemplate.query(sql, new ClassroomRowMapper());
    }

    public int updateClassroom(Classroom classroom){
        String sql = """
                Update classrooms set name=?, grade_level=? where id=?
                """;
        return jdbcTemplate.update(
                sql,
                classroom.getName(),
                classroom.getGradeLevel(),
                classroom.getId()
        );
    }

    public int deleteClassroom(Integer id){
        String sql = """
                Delete from classrooms where id =?
                """;
        return jdbcTemplate.update(sql, id);
    }

    public boolean existById(Integer id) {
        String sql = """
                SELECT COUNT(*) FROM classrooms WHERE id = ?
                """;
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, id);
        return count != null && count > 0;
    }


    static class ClassroomRowMapper implements RowMapper<Classroom> {

        @Override
        public Classroom mapRow(ResultSet rs, int rowNum) throws SQLException {
            Classroom classroom = new Classroom();
            classroom.setId(rs.getInt("id"));
            classroom.setTeacherId(rs.getInt("teacher_id"));
            classroom.setName(rs.getString("name"));
            classroom.setGradeLevel(rs.getInt("grade_level"));
            return classroom;
        }
    }

}


