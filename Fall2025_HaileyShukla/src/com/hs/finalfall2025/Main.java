/*
 * Starts the JavaFX program and shows the EmploymentForm window.
 * Author: HaileyShukla
 * COMP228 Final Fall 2025
 */
package com.hs.finalfall2025;
	
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;


public class Main extends Application {
	@Override
	public void start(Stage primaryStage) {
		try {
			BorderPane root = new BorderPane();
			EmploymentForm root1 = new EmploymentForm();
			Scene scene = new Scene(root1,800,600);
			primaryStage.setTitle("Final Exam - Fall 2025 - Employment Application");
			primaryStage.setScene(scene);
			primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
