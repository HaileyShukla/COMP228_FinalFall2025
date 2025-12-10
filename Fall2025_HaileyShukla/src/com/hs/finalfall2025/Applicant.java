/*
 * Applicant class for the form
 * Author: HaileyShukla
 * COMP228 Final Fall 2025
 */
package com.hs.finalfall2025;

public class Applicant {

    // primary key in ApplicantTable
    private int id;

    // applicant info
    private String fullName;
    private String contactNumber;
    private String highestEducation;

    // id
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // full name
    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    // contact number
    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    // highest education
    public String getHighestEducation() {
        return highestEducation;
    }

    public void setHighestEducation(String highestEducation) {
        this.highestEducation = highestEducation;
    }
}
