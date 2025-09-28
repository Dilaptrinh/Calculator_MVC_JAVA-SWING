// File: src/Listener/NumberListener.java
package Listener;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import view.Calculator_View;

public class Jbutton_Number_Listen implements ActionListener {
    private  Calculator_View view;
    
    public Jbutton_Number_Listen(Calculator_View view) {
        this.view = view;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Lấy nút đã được click
        JButton button = (JButton) e.getSource();
        String currentText = view.getjTextField_Dislay().getText();
        String buttonText = button.getText();

        // Nối số vào màn hình hiển thị
        if (currentText.equals("0")) {
            view.getjTextField_Dislay().setText(buttonText);
        } else {
            view.getjTextField_Dislay().setText(currentText + buttonText);
        }
    }
}