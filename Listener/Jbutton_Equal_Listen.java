/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Listener;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import model.Calculator_Model;
import view.Calculator_View;

/**
 *
 * @author Administrator
 */
public class Jbutton_Equal_Listen implements ActionListener{
    Calculator_View view;
    Calculator_Model model;
    public Jbutton_Equal_Listen(Calculator_Model model , Calculator_View view) {
        this.model = model;
        this.view = view;
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        JButton button = (JButton) e.getSource();
        if(button.getText().equals("=")){
            String current = view.jTextField_Dislay.getText();
            model.setNumber_Current(Double.parseDouble(current));
            double temp = model.getNumber_Current();
            
            double result = 0;
            switch (model.getOperator()) {
                case "+":
                    result = model.getNumber_Previous() +  model.getNumber_Current()  ;
                    break;
                case "-":
                    result = model.getNumber_Previous() -  model.getNumber_Current()  ;
                    break;
                case "*":
                    result = model.getNumber_Previous() *  model.getNumber_Current()  ;
                    break;    
                case "/":
                    if (temp == 0) {
                    System.out.println("Lỗi : không chia cho 0 !");
                    return;
                    }
                    result = model.getNumber_Previous() /  model.getNumber_Current()  ;
                    break;
                default:
                    throw new AssertionError();
            }
            double round_Result = Math.round(result *100000000.0)/100000000.0;
            if(round_Result == Math.floor(round_Result)){
                view.jTextField_Dislay.setText(String.valueOf((int)round_Result));
            }else view.getjTextField_Dislay().setText(round_Result+"");
            model.setIsFirstOperator(true);
        }
    }
    
}
