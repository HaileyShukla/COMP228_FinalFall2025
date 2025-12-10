/*
 * Applicant class for the form that communicates with the database
 * Author: HaileyShukla
 * COMP228 Final Fall 2025
 */
package com.hs.finalfall2025;

import java.sql.*;

public class ApplicantDao {

    public int insertApplicant(Applicant applicant) throws SQLException {
        String sql = "INSERT INTO ApplicantTable (full_name, contact_number, highest_education) " +
                     "VALUES (?, ?, ?)";

        try (Connection conn = DB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, applicant.getFullName());
            ps.setString(2, applicant.getContactNumber());
            ps.setString(3, applicant.getHighestEducation());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int newId = rs.getInt(1);
                    applicant.setId(newId);
                    return newId;
                }
            }
        }

        return 0; // or throw exception 
    }
}
