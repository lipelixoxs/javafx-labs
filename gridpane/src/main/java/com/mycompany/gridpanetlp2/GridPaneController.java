/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gridpanetlp2;

import javafx.fxml.FXML;
import javafx.scene.control.*;

/**
 *
 * @author aluno
 */
public class GridPaneController {
    
    @FXML private TextField nome, matricula;
    @FXML private ChoiceBox<String> curso, turno;
    @FXML private Label texto;
    
    @FXML private void mostrarTexto(){
        String n = nome.getText();
        String m = matricula.getText();
        String c = curso.getValue();
        String t = turno.getValue();
        texto.setText("Nome: " +n+ "\nMatrícula: " + m+ "\nCurso: " +c+"\nTurno: "+ t);
    }
    
    @FXML private void initialize(){
        curso.getItems().addAll("Informática", "Agropecuária", "Eletroténica", "Administração");
        turno.getItems().addAll("Matutino", "Vespertino", "Noturno");
    }
    
}
