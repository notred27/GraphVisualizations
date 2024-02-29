import javax.swing.WindowConstants;
import javax.swing.JFrame;

public class polar_trie {
    public static void main (String[] args){
        JFrame window = new JFrame();

        window.add(new ploar_canvas());
        window.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        window.pack();
        window.setVisible(true);
        
    }

}

