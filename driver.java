import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;


class driver{
    public static void main (String[] args){
        System.out.println("Hello world");

        JFrame window = new JFrame();

        window.add(new MyCanvas());
        window.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        window.pack();
        window.setVisible(true);

    }



    
}