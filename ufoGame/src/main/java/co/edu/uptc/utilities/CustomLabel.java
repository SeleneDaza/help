package co.edu.uptc.utilities;

import javax.swing.*;

import co.edu.uptc.views.GlobalView;

import java.awt.*;

public class CustomLabel extends JLabel {

    private String labelInfo;

    public CustomLabel(String text, int size) {
        labelInfo = text;
        setFont(GlobalView.TEXT_FONT_MEDIUM); 
        setForeground(new Color(255, 165, 0)); 
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g.create();
        
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

        g2d.setColor(Color.BLACK);
        g2d.drawString(getText(), getInsets().left + 2, getInsets().top + getFontMetrics(getFont()).getAscent() + 2);

        g2d.setColor(getForeground());
        g2d.drawString(getText(), getInsets().left, getInsets().top + getFontMetrics(getFont()).getAscent());

        g2d.dispose();
    }

    @Override
    public void setText(String text) {
        // TODO Auto-generated method stub
        super.setText(labelInfo+" "+text);
    }
}

