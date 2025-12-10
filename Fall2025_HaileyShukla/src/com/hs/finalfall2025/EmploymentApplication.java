/*
 * Holds the job-application info as a simple data object.
 * Author: HaileyShukla
 * COMP228 Final Fall 2025
 */
package com.hs.finalfall2025;

import java.math.BigDecimal;
import java.time.LocalDate;

public class EmploymentApplication {

    private int id;              // primary key in EmploymentTable
    private int applicantId;     // FK to ApplicantTable
    private LocalDate applicationDate;
    private BigDecimal desiredSalary;

    //id
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    //applicant id
    public int getApplicantId() {
        return applicantId;
    }

    public void setApplicantId(int applicantId) {
        this.applicantId = applicantId;
    }

    //application datr
    public LocalDate getApplicationDate() {
        return applicationDate;
    }

    public void setApplicationDate(LocalDate applicationDate) {
        this.applicationDate = applicationDate;
    }

    //desired salary
    public BigDecimal getDesiredSalary() {
        return desiredSalary;
    }

    public void setDesiredSalary(BigDecimal desiredSalary) {
        this.desiredSalary = desiredSalary;
    }
}
