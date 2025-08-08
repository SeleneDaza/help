package co.edu.uptc.views.UfoView;

import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JLabel;

import co.edu.uptc.utilities.CustomLabel;
import co.edu.uptc.utilities.PropertiesService;
import co.edu.uptc.views.GlobalView;

public class GameOver extends JDialog{

    private CustomLabel title;
    private PropertiesService ps;
    private JLabel imageLabel;
    
    public GameOver(){
        setSize(550,350);
        setLocationRelativeTo(null);
        setUndecorated(true);
        setLayout(null);
        init();
        initImage();
    }

    private void init(){
        title = new CustomLabel("", 40);
        title.setText("JUEGO TERMINADO");
        title.setFont(GlobalView.TITLE_FONT);
        title.setBounds(80,10,420,50);
        add(title);
    }

    private void initImage(){
        ps = new PropertiesService();
        imageLabel =  new JLabel();
        imageLabel.setBounds(200, 8, 200, 300);
        imageLabel.setIcon(resizeImageIcon(ps.getKeyValue("gameOverCat"),150,250));
        add(imageLabel);
    }

    private static ImageIcon resizeImageIcon(String imagePath, int width, int height) {
        ImageIcon icon = new ImageIcon(imagePath);
        Image image = icon.getImage(); 
        Image scaledImage = image.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(scaledImage); 
    }
}