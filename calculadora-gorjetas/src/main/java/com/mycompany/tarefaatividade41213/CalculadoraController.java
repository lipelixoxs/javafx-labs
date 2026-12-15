package com.mycompany.tarefaatividade41213;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class CalculadoraController {

    @FXML private Label label;
    @FXML private TextField conta;
    @FXML private Button dez;
    @FXML private Button quinze;
    @FXML private Button vinte;
    
    @FXML private void calcula10(){
        float valor = Float.parseFloat(conta.getText());
        
        label.setText("Valor da gorjeta é "+valor*0.10f+"R$");
    }
    
    @FXML private void calcula15(){
        float valor = Float.parseFloat(conta.getText());
        
        label.setText("Valor da gorjeta é "+valor*0.15f+"R$");
    }
    
    @FXML private void calcula20(){
        float valor = Float.parseFloat(conta.getText());
        
        label.setText("Valor da gorjeta é "+valor*0.20f+"R$");
    }
    
}
