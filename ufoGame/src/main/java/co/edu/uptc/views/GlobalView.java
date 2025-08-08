package co.edu.uptc.views;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontFormatException;
import java.io.File;
import java.io.IOException;

import co.edu.uptc.utilities.PropertiesService;

public class GlobalView {
    
    private static PropertiesService propertiesService = new PropertiesService();

    public static Color CLEAR_COLOR = new Color(0, 0, 0, 0);
    public static Color FOREGROUND_COLOR = new Color(255, 165, 0);
    public static Color SELECTED_OPTION = new Color(255, 255, 131,0);

    public static Font TITLE_FONT;
    public static Font TEXT_FONT_SMALL;
    public static Font TEXT_FONT_MEDIUM;
    public static Font BUTTON_FONT;

    static{
        Font titleFont = null;
        Font textFontSmall = null;
        Font textFontMedium = null;
        Font buttonFont = null;

        try{
            titleFont = Font.createFont(Font.TRUETYPE_FONT, new File(propertiesService.getKeyValue("titleFont"))).deriveFont(40f);
            textFontSmall = Font.createFont(Font.TRUETYPE_FONT, new File(propertiesService.getKeyValue("textFont"))).deriveFont(14f);
            textFontMedium = Font.createFont(Font.TRUETYPE_FONT, new File(propertiesService.getKeyValue("textFont"))).deriveFont(20f);
            buttonFont = Font.createFont(Font.TRUETYPE_FONT, new File(propertiesService.getKeyValue("titleFont"))).deriveFont(24f);
        }catch(FontFormatException | IOException e){
            e.printStackTrace();
        }

        TITLE_FONT = titleFont;
        TEXT_FONT_SMALL = textFontSmall;
        TEXT_FONT_MEDIUM = textFontMedium;
        BUTTON_FONT = buttonFont;
    }
}
