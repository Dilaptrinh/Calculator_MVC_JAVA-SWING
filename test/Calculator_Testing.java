/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

import controller.Calculator_Controller;
import model.Calculator_Model;
import view.Calculator_View;

/**
 *
 * @author Administrator
 */
public class Calculator_Testing {
    public static void main(String[] args){
        System.out.println("Hello World!");
        Calculator_Model model = new Calculator_Model(); 
        Calculator_View view = new Calculator_View();
        Calculator_Controller obj = new Calculator_Controller(model,view);
        
        
    }
}
