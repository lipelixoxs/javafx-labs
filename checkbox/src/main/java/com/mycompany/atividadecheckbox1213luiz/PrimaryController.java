package com.mycompany.atividadecheckbox1213luiz;

import java.io.IOException;
import javafx.scene.control.*;
import javafx.fxml.FXML;

public class PrimaryController {
    
    @FXML private Label label;
    @FXML private TextField testocampo;
    @FXML private CheckBox checkbox;
    @FXML private ChoiceBox<String> choicebox;
    
    @FXML private void mudaTexto(){
        String testinho = testocampo.getText();
        if(testinho.isEmpty()){
            label.setText("Digite um texto antes!");
        }else{
        label.setText(testinho);
        }
    }
    
    @FXML private void mudaCor(){
       String cor = choicebox.getValue();
       
       if(cor=="vermeio"){
           label.setStyle("-fx-text-fill: red");
       }else if(cor=="magento"){
           label.setStyle("-fx-text-fill: magenta");
       }else if(cor=="melzinho"){
           label.setStyle("-fx-text-fill: honeydew");
       }else if(cor=="ganhosbro"){
           label.setStyle("-fx-text-fill: gainsboro");
       }else if(cor=="chartreu"){
           label.setStyle("-fx-text-fill: chartreuse");
       }

    }
    
    @FXML private void limpa(){
        testocampo.clear();
        label.setText("");
        label.setStyle("-fx-text-fill: black");
    }
    
    @FXML private void negrito(){
        if(checkbox.isSelected()){
            label.setStyle("-fx-font-weight: bold");
        }else{
            label.setStyle("-fx-font-weight: normal");
        }
    }
    
    @FXML 
    private void initialize(){
        choicebox.getItems().addAll(
        "vermeio", "magento", "melzinho", "ganhosbro", "chartreu"
        );
    }


    @FXML
    private void switchToSecondary() throws IOException {
        App.setRoot("secondary");
        
    }
}
