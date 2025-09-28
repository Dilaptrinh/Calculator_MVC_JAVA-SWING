/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import Listener.Jbutton_Number_Listen;
import Listener.Jbutton_Operater_Listen;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JTextField;
import model.Calculator_Model;
import Listener.Jbutton_Delete_Listen;
import Listener.Jbutton_Dot_Listen;
import Listener.Jbutton_Equal_Listen;
import view.Calculator_View;

/**
 *
 * @author Administrator
 */
public final class Calculator_Controller {
    private Calculator_Model model;
    private Calculator_View view;
    public Calculator_Controller(Calculator_Model model , Calculator_View view){
        this.model = model;
        this.view = view;
        attachListen();
    }
    
    public void attachListen(){
        Jbutton_Number_Listen listen_Number = new Jbutton_Number_Listen(view);
        Jbutton_Delete_Listen listen_Delete = new Jbutton_Delete_Listen(model, view);
        Jbutton_Operater_Listen listen_Operater = new Jbutton_Operater_Listen(view, model);
        Jbutton_Equal_Listen listen_Equal = new Jbutton_Equal_Listen(model, view);
        Jbutton_Dot_Listen listen_Dot = new Jbutton_Dot_Listen(model, view);
        for (JButton number : view.getArray_Number_Button()){
            number.addActionListener(listen_Number);
        }
        
        view.getJbutton_Chia().addActionListener(listen_Operater);
        view.getJbutton_Cong().addActionListener(listen_Operater);
        view.getJbutton_Nhan().addActionListener(listen_Operater);
        view.getJbutton_Tru().addActionListener(listen_Operater);
        view.getJbutton_phay().addActionListener(listen_Dot);
        
        view.getJbutton_delete_full().addActionListener(listen_Delete);
        view.getJbutton_delete_single().addActionListener(listen_Delete );
        view.getJbutton_bang().addActionListener(listen_Equal);
    }
    
}
