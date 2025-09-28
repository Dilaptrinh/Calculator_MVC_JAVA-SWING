/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Administrator
 */
public class Calculator_Model {
    private double result;
    private double number_Current;
    private double number_Previous;
    private String operator;
    private boolean isFirstOperator = true;

    public boolean isIsFirstOperator() {
        return isFirstOperator;
    }

    public void setIsFirstOperator(boolean isFirstOperator) {
        this.isFirstOperator = isFirstOperator;
    }
    

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public double getNumber_Current() {
        return number_Current;
    }

    public void setNumber_Current(double number_Current) {
        this.number_Current = number_Current;
    }

    public double getNumber_Previous() {
        return number_Previous;
    }

    public void setNumber_Previous(double number_Previous) {
        this.number_Previous = number_Previous;
    }
    public double getResult() {
        return result;
    }

    public void setResult(double result) {
        this.result = result;
    }
    
    public void add(){
        this.result = number_Previous + number_Current;
    }
    
      public void subtract(){
        this.result = number_Previous - number_Current;
    }
    
      public void multiply(){
        this.result = number_Previous * number_Current;
    }  
      
      public void divide(){
        this.result = number_Previous / number_Current;
    }
   
    public void add(double num1 , double num2){
        this.result = num1 + num2;
    }
    
    public void subtract(double  num1 , double num2){
        this.result = num1 - num2;
    }
    public void multiply(double num1 , double num2){
        this.result = num1 * num2;
    }
    
    public void divide(double  num1 , double num2){
        this.result = num1 / num2;
    }

    public void setNumber_Prmodelevious(int i) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
