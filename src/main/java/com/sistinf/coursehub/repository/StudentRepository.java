package com.sistinf.coursehub.repository;

import com.sistinf.coursehub.model.Student;

import javax.sql.DataSource;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class    StudentRepository {
    private final DataSource dataSource;

    public StudentRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    /* TODO Step-by-step: SELECT studenti ordinati per id*/
    public List<Student> findAllOrdered() {

        String sql = "SELECT * FROM students ORDER BY id";
        List<Student> students = new ArrayList<>();

        try {
            Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Student student = new Student();

                student.setId(rs.getLong("id"));
                student.setFullName(rs.getString("full_name"));
                student.setEmail(rs.getString("email"));
                student.setEnrollmentDate(rs.getDate("enrollment_date").toLocalDate());
                student.setActive(rs.getBoolean("active"));

                students.add(student);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return students;
    }

    /* TODO Step-by-step: SELECT studenti attivi ordinati per id */
    public List<Student> findActiveOrdered() {

        String sql = "SELECT * FROM students WHERE active = TRUE ORDER BY id";
        List<Student> students = new ArrayList<>();

        try {
            Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Student student = new Student();

                student.setId(rs.getLong("id"));
                student.setFullName(rs.getString("full_name"));
                student.setEmail(rs.getString("email"));
                student.setEnrollmentDate(rs.getDate("enrollment_date").toLocalDate());
                student.setActive(rs.getBoolean("active"));

                students.add(student);;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return students;
    }

    /* TODO Step-by-step: SELECT studente per id */
    public Optional<Student> findById(Long id) {

        String sql = "SELECT * FROM students WHERE id = ?";

        try {
            Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Student student = new Student();

                student.setId(rs.getLong("id"));
                student.setFullName(rs.getString("full_name"));
                student.setEmail(rs.getString("email"));
                student.setEnrollmentDate(rs.getDate("enrollment_date").toLocalDate());
                student.setActive(rs.getBoolean("active"));

                return Optional.of(student);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return Optional.empty();
    }

    /* TODO Step-by-step: INSERT studente con chiave generata */
    public Student insert(String fullName, String email, LocalDate enrollmentDate, boolean active) {

        String sql = "INSERT INTO students(full_name, email, enrollment_date, active) VALUES (?, ?, ?, ?)";

        try {
            Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, fullName);
            ps.setString(2, email);
            ps.setDate(3, java.sql.Date.valueOf(enrollmentDate));
            ps.setBoolean(4, active);
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                Long id = rs.getLong(1);
                return new Student(id, fullName, email, enrollmentDate, active);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        throw new RuntimeException("Errore inserimento nel DB");
    }

    /* TODO Step-by-step: UPDATE active per id */
    public Student updateActive(Long id, boolean active) {

        String sql = "UPDATE students SET active = ? WHERE id = ?";

        try {
            Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setBoolean(1, active);
            ps.setLong(2, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return findById(id).isPresent() ? findById(id).get() : null;

    }

    /* TODO Step-by-step: COUNT studenti */
    public long countAll() {

        String sql = "SELECT COUNT(*) FROM students";

        try {

            Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getLong(1);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return 0;
    }

    /* TODO Step-by-step: COUNT studenti attivi */
    public long countActive() {

        String sql = "SELECT COUNT(*) FROM students WHERE active = TRUE";

        try {

            Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getLong(1);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return 0;
    }
}
