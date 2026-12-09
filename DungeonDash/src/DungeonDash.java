import java.io.FileNotFoundException;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class DungeonDash {

    public static void main(String[] args) {
        
    	String levelFile = "level1.txt";
        
    	try {
            GamePanel panel = new GamePanel(levelFile);
            JFrame frame = new JFrame("Dungeon Dash");
            
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(panel);
            frame.pack();
            frame.setResizable(false);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            panel.start();
        
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Could not find " + levelFile);
        
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, "Problem in " + levelFile + ":\n" + e.getMessage());
        }
    }
}
