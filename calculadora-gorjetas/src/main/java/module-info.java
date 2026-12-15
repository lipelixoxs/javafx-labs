module com.mycompany.tarefaatividade41213 {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.tarefaatividade41213 to javafx.fxml;
    exports com.mycompany.tarefaatividade41213;
}
