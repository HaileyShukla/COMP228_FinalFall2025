/*
 * Sends SQL commands to insert rows in EmploymentTable linked to an applicant.
 * Author: HaileyShukla
 * COMP228 Final Fall 2025
 */
package com.hs.finalfall2025;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EmploymentApplicationDao {

    public void insertApplication(EmploymentApplication app) throws SQLException {
        String sql = "INSERT INTO EmploymentTable (applicant_id, application_date, desired_salary) " +
                     "VALUES (?, ?, ?)";

        try (Connection conn = DB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, app.getApplicantId());
            ps.setDate(2, Date.valueOf(app.getApplicationDate()));
            ps.setBigDecimal(3, app.getDesiredSalary());

            ps.executeUpdate();
        }
    }
}
