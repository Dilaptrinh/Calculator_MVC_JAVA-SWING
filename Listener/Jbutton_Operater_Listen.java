/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Listener;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JTextField;
import model.Calculator_Model;
import view.Calculator_View;

/**
 *
 * @author Administrator
 */
public class Jbutton_Operater_Listen implements ActionListener{
    private Calculator_View view;
    private Calculator_Model model;

    public Jbutton_Operater_Listen(Calculator_View view, Calculator_Model model) {
        this.view = view;
        this.model = model;
    }
   

    
    @Override
    public void actionPerformed(ActionEvent e) {
        double current = Double.parseDouble(view.jTextField_Dislay.getText());
        String operator = e.getActionCommand();
        double result = 0;
        if(model.isIsFirstOperator()){
            model.setNumber_Previous(current);
            model.setIsFirstOperator(false);
        }else{
            switch (operator) {
                case "+":
                    result = model.getNumber_Previous() +  current  ;
                    break;
                case "-":
                    result = model.getNumber_Previous() -  current  ;
                    break;
                case "*":
                    result = model.getNumber_Previous() *  current  ;
                    break;    
                case "/":
                    if (current == 0) {
                    System.out.println("Lỗi : không chia cho 0 !");
                    return;
                    }
                    result = model.getNumber_Previous() /  current  ;
                    break;
                default:
                    throw new AssertionError();
                    
            }
            model.setNumber_Previous(result);    
            model.setOperator(operator);
        }    
        view.jTextField_Dislay.setText("");   
        model.setOperator(operator);
    }
}
