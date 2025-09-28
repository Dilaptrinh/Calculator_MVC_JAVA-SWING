/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Listener;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import model.Calculator_Model;
import view.Calculator_View;

/**
 *
 * @author Administrator
 */
public class Jbutton_Dot_Listen implements ActionListener{
    Calculator_View view;
    Calculator_Model model;
    public Jbutton_Dot_Listen(Calculator_Model model , Calculator_View view) {
        this.model = model;
        this.view = view;
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        String Dot = e.getActionCommand();
        String current = view.jTextField_Dislay.getText();
        Dot = current + Dot;
        view.getjTextField_Dislay().setText(Dot);
    }
    
    
}
