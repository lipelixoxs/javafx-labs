module com.mycompany.atividadecheckbox1213luiz {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.atividadecheckbox1213luiz to javafx.fxml;
    exports com.mycompany.atividadecheckbox1213luiz;
}
