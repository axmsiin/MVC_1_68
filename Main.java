import controller.LoginController;
import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        // Set system properties for better Thai font support
        System.setProperty("file.encoding", "UTF-8");
        System.setProperty("sun.jnu.encoding", "UTF-8");
        
        SwingUtilities.invokeLater(() -> {
            // Set Thai-compatible Look and Feel
            try {
                UIManager.setLookAndFeel(UIManager.getLookAndFeel());
                
                // Set default Thai font for all components
                Font thaiFont = new Font("Tahoma", Font.PLAIN, 12);
                Font thaiFontBold = new Font("Tahoma", Font.BOLD, 12);
                
                // Set fonts for all UI components
                UIManager.put("Label.font", thaiFont);
                UIManager.put("Button.font", thaiFont);
                UIManager.put("TextField.font", thaiFont);
                UIManager.put("TextArea.font", thaiFont);
                UIManager.put("RadioButton.font", thaiFont);
                UIManager.put("CheckBox.font", thaiFont);
                UIManager.put("ComboBox.font", thaiFont);
                UIManager.put("Table.font", thaiFont);
                UIManager.put("TableHeader.font", thaiFontBold);
                UIManager.put("TabbedPane.font", thaiFontBold);
                UIManager.put("OptionPane.messageFont", thaiFont);
                UIManager.put("OptionPane.buttonFont", thaiFont);
                UIManager.put("TitledBorder.font", thaiFontBold);
                UIManager.put("Menu.font", thaiFont);
                UIManager.put("MenuItem.font", thaiFont);
                UIManager.put("PopupMenu.font", thaiFont);
                UIManager.put("List.font", thaiFont);
                UIManager.put("Tree.font", thaiFont);
                UIManager.put("ToolTip.font", thaiFont);
                UIManager.put("ProgressBar.font", thaiFont);
                UIManager.put("Panel.font", thaiFont);
                
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            new LoginController().showLoginView();
        });
    }
}