module Fall2025_HaileyShukla {
	requires javafx.controls;
	requires javafx.fxml;
    requires java.sql;
	
	opens com.hs.finalfall2025 to javafx.graphics, javafx.fxml;
	exports com.hs.finalfall2025;
}
