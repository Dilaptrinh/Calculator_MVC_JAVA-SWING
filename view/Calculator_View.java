/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import Listener.Jbutton_Number_Listen;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 *
 * @author Administrator
 */
public class Calculator_View extends JFrame{
    private JButton jbutton_Cong , jbutton_Tru , jbutton_Nhan , jbutton_Chia, jbutton_bang , jbutton_phay , jbutton_delete_full , jbutton_delete_single ;
    private ArrayList<JButton> array_Number_Button ;
    private JPanel jpanel_Body;
    private JPanel jpanel_DisPlay;
    public JTextField jTextField_Dislay;
    public Calculator_View(){
        init();
        this.setVisible(true);
        
    }
    
    private void init(){
        this.setLocationRelativeTo(null);
        this.setTitle("Máy Tính");
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(300,400);
        
        jpanel_Body = new JPanel();
        jpanel_Body.setLayout(new GridLayout(6,3));
        array_Number_Button = new ArrayList<>();
        for(int i = 0 ;i < 10 ; i++){
            array_Number_Button.add(i, new JButton(i+""));
        }
        
     
        jbutton_delete_full = new JButton("D");
        jpanel_Body.add(jbutton_delete_full);
        jbutton_delete_single = new JButton("C");
        jpanel_Body.add(jbutton_delete_single);
       
        jbutton_Chia = new JButton("/");
        jpanel_Body.add(jbutton_Chia);
        jbutton_Nhan = new JButton("*");
        jpanel_Body.add(jbutton_Nhan);
        jbutton_Cong = new JButton("+");
        jpanel_Body.add(jbutton_Cong);
        jbutton_Tru = new JButton("-");
        jpanel_Body.add(jbutton_Tru);
        
        jpanel_Body.add(array_Number_Button.get(7));
        jpanel_Body.add(array_Number_Button.get(8));
        jpanel_Body.add(array_Number_Button.get(9));
        jpanel_Body.add(array_Number_Button.get(4));
        jpanel_Body.add(array_Number_Button.get(5));
        jpanel_Body.add(array_Number_Button.get(6));
        jpanel_Body.add(array_Number_Button.get(1));
        jpanel_Body.add(array_Number_Button.get(2));
        
        jpanel_Body.add(array_Number_Button.get(3));
        
        jpanel_Body.add(array_Number_Button.get(0));
        
        jbutton_phay = new JButton(".");
        jpanel_Body.add(jbutton_phay);
        
        jbutton_bang = new JButton("=");
        jpanel_Body.add(jbutton_bang);
        
        
        
        jpanel_DisPlay = new JPanel();
        jTextField_Dislay = new JTextField(25);
        jTextField_Dislay.setText("0");
        jTextField_Dislay.setEditable(false);
        jpanel_DisPlay.add(jTextField_Dislay);
        jTextField_Dislay.setSize(400, 300);
      
        
        this.setLayout(new BorderLayout());
        this.add(jpanel_DisPlay,BorderLayout.NORTH);
        this.add(jpanel_Body, BorderLayout.CENTER);
        
        
    }
    public void changeTextfield(String Text){
        jTextField_Dislay.setText(Text);
    }

    public JButton getJbutton_Cong() {
        return jbutton_Cong;
    }

    public void setJbutton_Cong(JButton jbutton_Cong) {
        this.jbutton_Cong = jbutton_Cong;
    }

    public JButton getJbutton_Tru() {
        return jbutton_Tru;
    }

    public void setJbutton_Tru(JButton jbutton_Tru) {
        this.jbutton_Tru = jbutton_Tru;
    }

    public JButton getJbutton_Nhan() {
        return jbutton_Nhan;
    }

    public void setJbutton_Nhan(JButton jbutton_Nhan) {
        this.jbutton_Nhan = jbutton_Nhan;
    }

    public JButton getJbutton_Chia() {
        return jbutton_Chia;
    }

    public void setJbutton_Chia(JButton jbutton_Chia) {
        this.jbutton_Chia = jbutton_Chia;
    }

    public JButton getJbutton_bang() {
        return jbutton_bang;
    }

    public void setJbutton_bang(JButton jbutton_bang) {
        this.jbutton_bang = jbutton_bang;
    }

    public JButton getJbutton_phay() {
        return jbutton_phay;
    }

    public void setJbutton_phay(JButton jbutton_phay) {
        this.jbutton_phay = jbutton_phay;
    }

    public JButton getJbutton_delete_full() {
        return jbutton_delete_full;
    }

    public void setJbutton_delete_full(JButton jbutton_delete_full) {
        this.jbutton_delete_full = jbutton_delete_full;
    }

    public JButton getJbutton_delete_single() {
        return jbutton_delete_single;
    }

    public void setJbutton_delete_single(JButton jbutton_delete_single) {
        this.jbutton_delete_single = jbutton_delete_single;
    }

    public ArrayList<JButton> getArray_Number_Button() {
        return array_Number_Button;
    }

    public void setArray_Number_Button(ArrayList<JButton> array_Number_Button) {
        this.array_Number_Button = array_Number_Button;
    }

    public JPanel getJpanel_Body() {
        return jpanel_Body;
    }

    public void setJpanel_Body(JPanel jpanel_Body) {
        this.jpanel_Body = jpanel_Body;
    }

    public JPanel getJpanel_DisPlay() {
        return jpanel_DisPlay;
    }

    public void setJpanel_DisPlay(JPanel jpanel_DisPlay) {
        this.jpanel_DisPlay = jpanel_DisPlay;
    }

    public JTextField getjTextField_Dislay() {
        return jTextField_Dislay;
    }

    public void setjTextField_Dislay(JTextField jTextField_Dislay) {
        this.jTextField_Dislay = jTextField_Dislay;
    }
}
