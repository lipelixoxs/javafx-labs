module com.mycompany.gridpanetlp2 {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.gridpanetlp2 to javafx.fxml;
    exports com.mycompany.gridpanetlp2;
}
