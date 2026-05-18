package com.sistinf.coursehub.repository;

import com.sistinf.coursehub.model.Course;

import javax.sql.DataSource;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CourseRepository {
    private final DataSource dataSource;

    public CourseRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    /* TODO Step-by-step: SELECT corsi ordinati */
    public List<Course> findAllOrdered() {

        String sql = "SELECT * FROM courses ORDER BY id";
        List<Course> courses = new ArrayList<>();

        try {

            Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Course course = new Course(
                    rs.getLong("id"),
                    rs.getString("title"),
                    rs.getString("category"),
                    rs.getInt("max_seats"),
                    rs.getDate("created_at").toLocalDate(),
                    rs.getBoolean("active") );

                courses.add(course);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return courses;
    }

    /* TODO Step-by-step: SELECT corsi attivi ordinati */
    public List<Course> findActiveOrdered() {

        String sql = "SELECT * FROM courses WHERE active = TRUE ORDER BY id";
        List<Course> courses = new ArrayList<>();

        try {

            Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Course course = new Course(
                        rs.getLong("id"),
                        rs.getString("title"),
                        rs.getString("category"),
                        rs.getInt("max_seats"),
                        rs.getDate("created_at").toLocalDate(),
                        rs.getBoolean("active") );

                courses.add(course);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return courses;
    }

    /* TODO Step-by-step: SELECT corso per id */
    public Optional<Course> findById(Long id) {

        String sql = "SELECT * FROM courses WHERE id = ?";

        try {

            Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return Optional.of(new Course(
                        rs.getLong("id"),
                        rs.getString("title"),
                        rs.getString("category"),
                        rs.getInt("max_seats"),
                        rs.getDate("created_at").toLocalDate(),
                        rs.getBoolean("active") ) );
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

         return Optional.empty();
    }

    /* TODO Step-by-step: INSERT corso con chiave generata */
    public Course insert(String title, String category, int maxSeats, LocalDate createdAt, boolean active) {

        String sql = "INSERT INTO courses(title, category, max_seats, created_at, active) VALUES (?, ?, ?, ?, ?)";

        try {

            Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, title);
            ps.setString(2, category);
            ps.setInt(3, maxSeats);
            ps.setDate(4, java.sql.Date.valueOf(createdAt));
            ps.setBoolean(5, active);

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return new Course(
                        rs.getLong(1),
                        title,
                        category,
                        maxSeats,
                        createdAt,
                        active );
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    /* TODO Step-by-step: COUNT corsi */
    public long countAll() {

        String sql = "SELECT COUNT(*) FROM courses";

        try {

            Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs =  ps.executeQuery();

            if (rs.next()) {
                return rs.getLong(1);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return 0;
    }

    /* TODO Step-by-step: COUNT corsi attivi */
    public long countActive() {
        String sql = "SELECT COUNT(*) FROM courses WHERE active = TRUE";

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
