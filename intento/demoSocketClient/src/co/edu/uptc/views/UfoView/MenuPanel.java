package co.edu.uptc.views.UfoView;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import java.awt.*;

import co.edu.uptc.utilities.PropertiesService;
import co.edu.uptc.views.GlobalView;

public class MenuPanel extends JPanel {

    private JLabel title;
    private PropertiesService ps;
    private Image backgroundImage;

    public MenuPanel() {
        ps = new PropertiesService();
        backgroundImage = new ImageIcon(ps.getKeyValue("menuImage")).getImage();
        setLayout(new BorderLayout());

        initTitle();
    }

    private void initTitle(){
        title = new JLabel("Caza Lunar");
        title.setFont(GlobalView.TITLE_FONT);
        title.setForeground(GlobalView.FOREGROUND_COLOR);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        add(title, BorderLayout.NORTH);
    }
    
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponents(g);
        g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
    }
}