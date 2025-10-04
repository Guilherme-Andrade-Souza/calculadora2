package com.controller;

import com.calculadora.LogicaCalculo;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class CalculadoraController {
    
    @FXML
    public Label telaResultado;

    private StringBuilder expressao = new StringBuilder("0");

    @FXML
    public void processarNumero(ActionEvent clique) {
        Button button = (Button) clique.getSource();
        if(expressao.toString().equals("0")){
            expressao.setLength(0);
        }
        expressao.append(button.getText());
        atualizarLabel();
    }

    @FXML
    public void processarOperacao(ActionEvent clique){
        Button button = (Button) clique.getSource();
        if(!expressao.toString().equals("0")){
            expressao.append(" ").append(button.getText()).append(" ");
            atualizarLabel();
        }
    }

    @FXML
    public void processarEnter(ActionEvent clique){
        if(!expressao.toString().equals("0")){
            String[] numerais = expressao.toString().split(" ");

            if (numerais.length == 3) {
                double num1 = Double.parseDouble(numerais[0]);
                String operador = numerais[1];
                double num2 = Double.parseDouble(numerais[2]);
                
                expressao.setLength(0);
                expressao.append(LogicaCalculo.calcular(num1, operador, num2));
                atualizarLabel();
            }
        }

    }

    @FXML
    public void processarDelete(ActionEvent clique){
        expressao.setLength(0);
        expressao.append(0);
        atualizarLabel();
    }

    public void atualizarLabel(){
        telaResultado.setText(expressao.toString());
    }

}
