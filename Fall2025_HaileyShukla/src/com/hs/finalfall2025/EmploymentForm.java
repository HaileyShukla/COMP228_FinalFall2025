/*
 * Employment form 
 * Author: HaileyShukla
 * COMP228 Final Fall 2025
 */
package com.hs.finalfall2025;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;

import java.math.BigDecimal;
import java.time.LocalDate;

public class EmploymentForm extends GridPane {

    // DAOs
    private final ApplicantDao applicantDao = new ApplicantDao();
    private final EmploymentApplicationDao employmentDao = new EmploymentApplicationDao();

    //controls 
    private TextField fullNameTf;
    private TextField addressTf;
    private TextField contactTf;
    private TextField emailTf;
    private TextField educationTf;

    private RadioButton maleRb;
    private RadioButton femaleRb;
    private RadioButton otherRb;

    private DatePicker datePicker;
    private TextField positionTf;
    private TextField salaryTf;

    private RadioButton authYesRb;
    private RadioButton authNoRb;
    private RadioButton relYesRb;
    private RadioButton relNoRb;
    private TextField relDetailTf;

    public EmploymentForm() {

        setHgap(10);
        setVgap(10);
        setPadding(new Insets(20));
        setAlignment(Pos.TOP_LEFT);

        // title
        Label titleLabel = new Label("Employment Application Form");
        titleLabel.setStyle("-fx-font-size: 18; -fx-font-weight: bold;");
        add(titleLabel, 0, 0, 2, 1);

        // personal information header
        Label personalTitle = new Label("Personal Information");
        personalTitle.setStyle("-fx-font-size: 14; -fx-font-weight: bold;");
        add(personalTitle, 0, 1, 2, 1);

        // full name
        fullNameTf = new TextField();
        add(new Label("Full Name:"), 0, 2);
        add(fullNameTf, 1, 2);

        // current address
        addressTf = new TextField();
        add(new Label("Current Address:"), 0, 3);
        add(addressTf, 1, 3);

        // contact number
        contactTf = new TextField();
        add(new Label("Contact Number:"), 0, 4);
        add(contactTf, 1, 4);

        // email
        emailTf = new TextField();
        add(new Label("Email Address:"), 0, 5);
        add(emailTf, 1, 5);

        // highest education
        educationTf = new TextField();
        add(new Label("Highest Educational Attainment:"), 0, 6);
        add(educationTf, 1, 6);

        // gender
        maleRb = new RadioButton("Male");
        femaleRb = new RadioButton("Female");
        otherRb = new RadioButton("Other");

        ToggleGroup genderGroup = new ToggleGroup();
        maleRb.setToggleGroup(genderGroup);
        femaleRb.setToggleGroup(genderGroup);
        otherRb.setToggleGroup(genderGroup);

        HBox genderBox = new HBox(10, maleRb, femaleRb, otherRb);
        genderBox.setAlignment(Pos.CENTER_LEFT);

        add(new Label("Gender:"), 0, 7);
        add(genderBox, 1, 7);

        // employment eligibility
        Label eligTitle = new Label("Employment Eligibility");
        eligTitle.setStyle("-fx-font-size: 14; -fx-font-weight: bold;");
        add(eligTitle, 0, 8, 2, 1);

        // date available
        datePicker = new DatePicker();
        add(new Label("Date Available:"), 0, 9);
        add(datePicker, 1, 9);

        // desired position
        positionTf = new TextField();
        add(new Label("Desired Position:"), 0, 10);
        add(positionTf, 1, 10);

        // desired salary
        salaryTf = new TextField();
        add(new Label("Desired Salary:"), 0, 11);
        add(salaryTf, 1, 11);

        // authorized work
        authYesRb = new RadioButton("Yes");
        authNoRb  = new RadioButton("No");
        ToggleGroup authGroup = new ToggleGroup();
        authYesRb.setToggleGroup(authGroup);
        authNoRb.setToggleGroup(authGroup);

        HBox authBox = new HBox(10, authYesRb, authNoRb);
        authBox.setAlignment(Pos.CENTER_LEFT);

        add(new Label("Are you legally authorized to work in the country?"), 0, 12);
        add(authBox, 1, 12);

        // relatives working here or not
        relYesRb = new RadioButton("Yes");
        relNoRb  = new RadioButton("No");
        ToggleGroup relGroup = new ToggleGroup();
        relYesRb.setToggleGroup(relGroup);
        relNoRb.setToggleGroup(relGroup);

        HBox relBox = new HBox(10, relYesRb, relNoRb);
        relBox.setAlignment(Pos.CENTER_LEFT);

        add(new Label("Do you have relatives working for our company?"), 0, 13);
        add(relBox, 1, 13);

        //if yes, explain 
        relDetailTf = new TextField();
        add(new Label("If yes, please explain further:"), 0, 14);
        add(relDetailTf, 1, 14);

        // submit button
        Button submitButton = new Button("Submit Application");
        HBox buttonBox = new HBox(submitButton);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);
        add(buttonBox, 1, 15);

        submitButton.setOnAction(e -> onSubmit());
    }

    private void onSubmit() {
        try {
            // validation

            String fullName = fullNameTf.getText().trim();
            if (fullName.isEmpty() || fullName.length() > 50 || !fullName.matches("[a-zA-Z ]+")) {
                showAlert("Full Name must be letters only and max 50 characters.");
                return;
            }

            String address = addressTf.getText().trim();
            if (address.isEmpty()) {
                showAlert("Current Address is required.");
                return;
            }

            String contact = contactTf.getText().trim();
            if (!contact.matches("\\d{10}")) {
                showAlert("Contact Number must be exactly 10 digits.");
                return;
            }

            String email = emailTf.getText().trim();
            if (!email.matches(".+@.+\\..+")) {
                showAlert("Please enter a valid Email Address.");
                return;
            }

            String education = educationTf.getText().trim();
            if (education.isEmpty()) {
                showAlert("Highest Educational Attainment is required.");
                return;
            }

            String gender = null;
            if (maleRb.isSelected())      gender = "Male";
            else if (femaleRb.isSelected()) gender = "Female";
            else if (otherRb.isSelected())  gender = "Other";
            if (gender == null) {
                showAlert("Please select a Gender.");
                return;
            }

            LocalDate dateAvail = datePicker.getValue();
            if (dateAvail == null) {
                showAlert("Please select Date Available.");
                return;
            }

            String position = positionTf.getText().trim();
            if (position.isEmpty()) {
                showAlert("Desired Position is required.");
                return;
            }

            String salaryStr = salaryTf.getText().trim();
            if (!salaryStr.matches("\\d{1,8}(\\.\\d{1,2})?")) {
                showAlert("Desired Salary must be up to 8 digits with up to 2 decimals.");
                return;
            }
            BigDecimal salary = new BigDecimal(salaryStr);

            Boolean hasRelatives = relYesRb.isSelected() ? true :
                                   relNoRb.isSelected()  ? false : null;
            String relativesDetail = relDetailTf.getText().trim();
            if (hasRelatives && relativesDetail.isEmpty()) {
                showAlert("Please explain which relatives work in the company.");
                return;
            }

            // build model objects 
            Applicant a = new Applicant();
            a.setFullName(fullName);
            a.setContactNumber(contact);
            a.setHighestEducation(education);

            EmploymentApplication app = new EmploymentApplication();
            app.setApplicationDate(dateAvail);
            app.setDesiredSalary(salary);

            // save into DB 
            int applicantId = applicantDao.insertApplicant(a);
            app.setApplicantId(applicantId);
            employmentDao.insertApplication(app);

            System.out.println("Application saved");
            showAlert("Your application was saved.");

        } catch (Exception ex) {
            ex.printStackTrace();
            System.out.println("Save failed");
            showAlert("Error: application was not saved.\n" + ex.getMessage());
        }
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
