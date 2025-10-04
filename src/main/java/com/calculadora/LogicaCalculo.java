package com.calculadora;

public class LogicaCalculo {

    public static double calcular(double num1, String operador, double num2 ){
        switch (operador) {
            case "+":
                return num1 + num2;
            case "-":
                return num1 - num2;
            case "*":
                return num1 * num2;
            case "/":
                if(num2 == 0){
                    throw new ArithmeticException("Divisão por zero.");
                }
                return num1 / num2;
            default:
                throw new IllegalArgumentException("Operação inválida: "+ operador);
            
        }

    }


}
