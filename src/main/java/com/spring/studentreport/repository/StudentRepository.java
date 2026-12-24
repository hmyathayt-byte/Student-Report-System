package com.spring.studentreport.repository;




import com.spring.studentreport.entity.Student;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.CallableStatementCallback;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class StudentRepository {

    private final JdbcTemplate jdbcTemplate;

    public StudentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // 1. Get All Students
    public List<Student> getAllStudents() {

        return jdbcTemplate.execute(
            "{CALL sp_get_all_students()}",
            (CallableStatementCallback<List<Student>>) cs -> {

                List<Student> students = new ArrayList<>();

                boolean hasResult = cs.execute();

                if (hasResult) {
                    try (ResultSet rs = cs.getResultSet()) {

                        while (rs.next()) {

                            Student student = new Student();

                            student.setId(rs.getInt("id"));
                            student.setName(rs.getString("name"));
                            student.setEmail(rs.getString("email"));
                            student.setCourse(rs.getString("course"));
                            student.setPhone(rs.getString("phone"));

                            students.add(student);
                        }
                    }
                }

                return students;
            }
        );
    }

    // 2. Get Student By ID
    public Optional<Student> getStudentById(int id) {

        return jdbcTemplate.execute(
            "{CALL sp_get_student_by_id(?)}",
            (CallableStatementCallback<Optional<Student>>) cs -> {

                cs.setInt(1, id);

                try (ResultSet rs = cs.executeQuery()) {

                    if (rs.next()) {

                        Student student = new Student();

                        student.setId(rs.getInt("id"));
                        student.setName(rs.getString("name"));
                        student.setEmail(rs.getString("email"));
                        student.setCourse(rs.getString("course"));
                        student.setPhone(rs.getString("phone"));

                        return Optional.of(student);
                    }
                }

                return Optional.empty();
            }
        );
    }

 // Add Student
    public void addStudent(Student student) {

        jdbcTemplate.execute(
            "{CALL sp_add_student(?,?,?,?)}",
            (CallableStatementCallback<Void>) cs -> {

                cs.setString(1, student.getName());
                cs.setString(2, student.getEmail());
                cs.setString(3, student.getCourse());
                cs.setString(4, student.getPhone());

                cs.execute();
                return null;
            }
        );
    }

    // Update Student
    public void updateStudent(int id, Student student) {

        jdbcTemplate.execute(
            "{CALL sp_update_student(?,?,?,?,?)}",
            (CallableStatementCallback<Void>) cs -> {

                cs.setInt(1, id);
                cs.setString(2, student.getName());
                cs.setString(3, student.getEmail());
                cs.setString(4, student.getCourse());
                cs.setString(5, student.getPhone());

                cs.execute();
                return null;
            }
        );
    }

    // Delete Student
    public void deleteStudent(int id) {

        jdbcTemplate.execute(
            "{CALL sp_delete_student(?)}",
            (CallableStatementCallback<Void>) cs -> {

                cs.setInt(1, id);

                cs.execute();
                return null;
            }
        );
    }
}
