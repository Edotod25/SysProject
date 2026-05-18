package com.sistinf.coursehub.repository;

import com.sistinf.coursehub.dto.EnrollmentRow;
import com.sistinf.coursehub.model.Enrollment;
import com.sistinf.coursehub.model.EnrollmentStatus;

import javax.imageio.plugins.jpeg.JPEGImageReadParam;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EnrollmentRepository {
    private final DataSource dataSource;

    public EnrollmentRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    /* TODO Step-by-step: verifica duplicato student+course */
    public boolean existsByStudentIdAndCourseId(Long studentId, Long courseId) {

        String sql = "select count(*) from enrollments where student_id = ? and course_id = ?";

        try {

            Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setLong(1, studentId);
            ps.setLong(2, courseId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getLong(1) > 0;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return false;
    }

    /* TODO Step-by-step: count iscrizioni ACTIVE per corso */
    public long countByCourseIdAndStatus(Long courseId, String status) {

        String sql = "select count(*) from enrollments where course_id = ? and status = ?";

        try {

            Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setLong(1, courseId);
            ps.setString(2, status);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getLong(1);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return 0;


    }

    /* TODO Step-by-step: INSERT enrollment */
    public Enrollment insert(Long studentId, Long courseId, LocalDateTime enrolledAt, String status) {

        String sql = "INSERT INTO enrollments(student_id, course_id, enrolled_at, status) VALUES (?, ?, ?, ?)";

        try {

            Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);

            ps.setLong(1, studentId);
            ps.setLong(2, courseId);
            ps.setTimestamp(3, java.sql.Timestamp.valueOf(enrolledAt));
            ps.setString(4, status);

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return new Enrollment(rs.getLong(1), studentId, courseId, enrolledAt, EnrollmentStatus.fromJson(status));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    /* TODO Step-by-step: find enrollment by id */
    public Optional<Enrollment> findById(Long id) {

        String sql = "SELECT * FROM enrollments WHERE id = ?";

        try {

            Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return Optional.of(new Enrollment(
                        rs.getLong("id"),
                        rs.getLong("student_id"),
                        rs.getLong("course_id"),
                        rs.getTimestamp("enrolled_at").toLocalDateTime(),
                        EnrollmentStatus.fromJson(rs.getString("status")) ) );
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return Optional.empty();
    }

    /* TODO Step-by-step: find enrollment by student_id */
    public List<Enrollment> findByStudentId(Long student_id) {

        String sql = "SELECT * FROM enrollments WHERE student_id = ?";
        List<Enrollment> enrollments = new ArrayList<>();

        try {

            Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setLong(1, student_id);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                enrollments.add(new Enrollment(
                        rs.getLong("id"),
                        rs.getLong("student_id"),
                        rs.getLong("course_id"),
                        rs.getTimestamp("enrolled_at").toLocalDateTime(),
                        EnrollmentStatus.fromJson(rs.getString("status")) ) );

            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return enrollments;
    }

    /* TODO Step-by-step: update status enrollment */
    public Enrollment updateStatus(Long id, String newStatus) {

        String sql = "UPDATE enrollments SET status = ? WHERE id = ?";

        try {

            Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, newStatus);
            ps.setLong(2, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return findById(id).isPresent() ? findById(id).get() : null;
    }

    /* TODO Step-by-step: query JOIN per tabella frontend */
    public List<EnrollmentRow> findAllRows() {

        String sql = "SELECT e.id as enrollment_id, e.student_id, s.full_name as student_name, e.course_id, c.title as course_title, e.status, e.enrolled_at FROM enrollments e JOIN students s ON e.student_id = s.id JOIN courses c ON e.course_id = c.id ORDER BY e.id";
        List<EnrollmentRow> corsi = new ArrayList<>();

        try {

            Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                corsi.add(new EnrollmentRow(
                        rs.getLong("enrollment_id"),
                        rs.getLong("student_id"),
                        rs.getString("student_name"),
                        rs.getLong("course_id"),
                        rs.getString("course_title"),
                        rs.getString("status"),
                        rs.getTimestamp("enrolled_at").toLocalDateTime()
                ));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return corsi;
    }

    /* TODO Step-by-step: query JOIN filtrata per studente */
    public List<EnrollmentRow> findByStudentIdRows(Long studentId) {

        String sql = "SELECT e.id as enrollment_id, e.student_id, s.full_name as student_name, e.course_id, c.title as course_title, e.status, e.enrolled_at FROM enrollments e JOIN students s ON e.student_id = s.id JOIN courses c ON e.course_id = c.id WHERE e.student_id = ? ORDER BY e.id";
        List<EnrollmentRow> corsi = new ArrayList<>();

        try {

            Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setLong(1, studentId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                corsi.add(new EnrollmentRow(
                        rs.getLong("enrollment_id"),
                        rs.getLong("student_id"),
                        rs.getString("student_name"),
                        rs.getLong("course_id"),
                        rs.getString("course_title"),
                        rs.getString("status"),
                        rs.getTimestamp("enrolled_at").toLocalDateTime()
                ));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return corsi;
    }

    /* TODO Step-by-step: query JOIN filtrata per corso */
    public List<EnrollmentRow> findByCourseIdRows(Long courseId) {

        String sql = "SELECT e.id as enrollment_id, e.student_id, s.full_name as student_name, e.course_id, c.title as course_title, e.status, e.enrolled_at FROM enrollments e JOIN students s ON e.student_id = s.id JOIN courses c ON e.course_id = c.id WHERE e.course_id = ? ORDER BY e.id";
        List<EnrollmentRow> corsi = new ArrayList<>();

        try {

            Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setLong(1, courseId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                corsi.add(new EnrollmentRow(
                        rs.getLong("enrollment_id"),
                        rs.getLong("student_id"),
                        rs.getString("student_name"),
                        rs.getLong("course_id"),
                        rs.getString("course_title"),
                        rs.getString("status"),
                        rs.getTimestamp("enrolled_at").toLocalDateTime()
                ));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return corsi;
    }

    /* TODO Step-by-step: cambiare status a CANCELLED da student_id*/
    public Optional<Enrollment> updateEnrollment(Long studentId, String newStatus) {

        String sql = "UPDATE enrollments SET status = ? WHERE student_id = ?";

        try {

            Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, newStatus);
            ps.setLong(2, studentId);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return findById(studentId).isPresent() ? findById(studentId) : Optional.empty();
    }

    /* TODO Step-by-step: COUNT iscrizioni */
    public long countAll() {

        String sql = "SELECT count(*) FROM enrollments";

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

    /* TODO Step-by-step: COUNT iscrizioni ACTIVE */
    public long countActive() {
        String sql = "SELECT count(*) FROM enrollments WHERE status = 'active'";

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
