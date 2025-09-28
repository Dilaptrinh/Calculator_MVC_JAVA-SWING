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
public class Jbutton_Delete_Listen implements ActionListener{
    Calculator_View view;
    Calculator_Model model;
    public Jbutton_Delete_Listen(Calculator_Model model , Calculator_View view) {
        this.model = model;
        this.view = view;
    }
    @Override
    public void actionPerformed(ActionEvent e){
        view.getjTextField_Dislay().setText("0");
        String button = e.getActionCommand();
        if(button.equals("D")){
        model.setNumber_Current(0);
        model.setNumber_Prmodelevious(0);
        model.setOperator("");
        model.setIsFirstOperator(true);
        }else if(button.equals("C")){
            view.getjTextField_Dislay().setText("0");
        }else{
            System.out.println("LOI");
        }
    }
    
    
}
