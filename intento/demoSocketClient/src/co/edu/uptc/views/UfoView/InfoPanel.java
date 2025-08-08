package co.edu.uptc.views.UfoView;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JCheckBox;
import javax.swing.JDialog;

import co.edu.uptc.utilities.CustomLabel;
import co.edu.uptc.views.GlobalView;

public class InfoPanel extends JDialog implements KeyListener{

    private CustomLabel scoreUfo;
    private CustomLabel creashedUfo;
    private CustomLabel flyingUfo;
    private CustomLabel speed;
    private CustomLabel time;
    private JCheckBox checkBox;
    private boolean isChecked = false; 

    public InfoPanel(double x, double y){
        setSize(220,300);
        setLocation((int)x+20,(int)y+40);
        setUndecorated(true);
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));
        setBackground(new Color(0, 0, 0, 0));
        setFocusable(true);
        setAlwaysOnTop(true);
        addKeyListener(this);
        requestFocusInWindow();
        initLabels();
        initCheckBox();
    }

    public void initLabels(){
        creashedUfo = new CustomLabel("Ovnis estrellados",15);
        flyingUfo = new CustomLabel("Ovnis volando",15);
        scoreUfo = new CustomLabel("",30);
        speed = new CustomLabel("Velocidad Ovnis", 15);
        time  = new CustomLabel("Tiempo de aparición", 15);
        
        scoreUfo.setFont(GlobalView.TITLE_FONT);
        addLabels();
    }

    private void addLabels(){
        add(scoreUfo);
        add(Box.createVerticalStrut(25));
        add(flyingUfo);
        add(Box.createVerticalStrut(10));
        add(creashedUfo);
        add(Box.createVerticalStrut(10));
        add(speed);
        add(Box.createVerticalStrut(10));
        add(time);
    }

    public void initCheckBox(){
        checkBox = new JCheckBox("Trayectoria Visible");
        checkBox.setBackground(GlobalView.CLEAR_COLOR);
        checkBox.setFont(GlobalView.TEXT_FONT_MEDIUM); 
        checkBox.setForeground(GlobalView.FOREGROUND_COLOR); 

        add(checkBox);
    }

    public boolean checkBox(){
        checkBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (checkBox.isSelected()) {
                    isChecked = true;
                } else {
                    isChecked = false;
                }
            }
        });
        return isChecked;
    }

    public void infoLabels(int crashed, int flying, int score){
        creashedUfo.setText(""+crashed);
        flyingUfo.setText(""+flying);
        scoreUfo.setText(""+score);
    }

    public void initSettingInfo(int speedInt, int timeInt){
        speed.setText(""+speedInt);
        time.setText(""+timeInt);
    }

    @Override
    public void keyTyped(KeyEvent e) {
        if (e.getKeyChar() == 'q' && this.isVisible()) {
            setVisible(false);
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
}