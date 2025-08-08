package co.edu.uptc.utilities;

import javax.swing.JButton;

import co.edu.uptc.views.GlobalView;

import java.awt.*;

public class DesignButton extends JButton{
    public DesignButton(String text) {
        super(text);
        setAlignmentX(Component.CENTER_ALIGNMENT);
        setFocusPainted(false);
        setFont(GlobalView.BUTTON_FONT); 
        setForeground(Color.ORANGE);
        setBackground(Color.BLACK);
        setBorderPainted(false);
        setMaximumSize(new Dimension(200, 40)); 
    }
}
