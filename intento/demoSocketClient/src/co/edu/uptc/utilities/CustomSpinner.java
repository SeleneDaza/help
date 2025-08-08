package co.edu.uptc.utilities;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import co.edu.uptc.views.GlobalView;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CustomSpinner extends JSpinner {

    private JLabel displayLabel;
    private JButton leftButton;
    private JButton rightButton;
    private int[] values;
    private int currentIndex;

    public CustomSpinner(int[] values, int width, int height) {
        this.values = values;
        this.currentIndex = 0;
        setupComponents(width,height);
    }

    private void setupComponents(int width, int height) {
        this.setLayout(new BorderLayout());
        rightButton(height);
        leftButton(height);

        displayLabel = new JLabel(""+values[currentIndex], SwingConstants.CENTER);
        displayLabel.setFont(GlobalView.TEXT_FONT_SMALL);
        displayLabel.setOpaque(true);
        displayLabel.setBorder(new EmptyBorder(5, 5, 5, 5));
        displayLabel.setPreferredSize(new Dimension(width, height));
        this.add(displayLabel, BorderLayout.CENTER);
    }

    private void rightButton(int height){
        rightButton = new JButton(">");
        rightButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { 
                moveRight();
            }
        });
        this.add(rightButton, BorderLayout.EAST);
    }

    private void leftButton(int height){
        leftButton = new JButton("<");
        leftButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { 
                moveLeft();
            }
        });  
        this.add(leftButton, BorderLayout.WEST);
    }

    private void moveLeft() {
        if (currentIndex > 0) {
            currentIndex--;
        } else {
            currentIndex = values.length - 1; 
        }
        displayLabel.setText(""+values[currentIndex]);
    }

    private void moveRight() {
        if (currentIndex < values.length - 1) {
            currentIndex++;
        } else {
            currentIndex = 0;
        }
        displayLabel.setText(""+values[currentIndex]);
    }

    public int getCurrentIndex(){
        return values[currentIndex];
    }
}