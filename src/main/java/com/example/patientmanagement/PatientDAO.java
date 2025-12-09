package com.example.patientmanagement;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

public class PatientDAO {
    private final JdbcTemplate jdbcTemplate;

    public PatientDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Add new patient
    public void addPatient(Patient patient) {
        String sql = "INSERT INTO patients (name, age, disease) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql, patient.getName(), patient.getAge(), patient.getDisease());
    }

    // Delete patient by ID
    public void deletePatient(int id) {
        String sql = "DELETE FROM patients WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }

    // Update patient
    public void updatePatient(Patient patient) {
        String sql = "UPDATE patients SET name = ?, age = ?, disease = ? WHERE id = ?";
        jdbcTemplate.update(sql, patient.getName(), patient.getAge(), patient.getDisease(), patient.getId());
    }

    // Get all patients
    public List<Patient> getAllPatients() {
        String sql = "SELECT * FROM patients ORDER BY id";
        return jdbcTemplate.query(sql, new PatientRowMapper());
    }

    // Get single patient by ID
    public Patient getPatient(int id) {
        String sql = "SELECT * FROM patients WHERE id = ?";
        try {
            return jdbcTemplate.queryForObject(sql, new PatientRowMapper(), id);
        } catch (Exception e) {
            return null; // No record found
        }
    }

    private static class PatientRowMapper implements RowMapper<Patient> {
        @Override
        public Patient mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new Patient(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getInt("age"),
                rs.getString("disease")
            );
        }
    }
}
