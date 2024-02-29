import javax.swing.JPanel;
import javax.swing.Timer;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

class MyCanvas extends JPanel {

        private static final int CLOCK_DELAY = 10;
        ArrayList<Node> nodeList = new ArrayList<Node>();
        Node anchor = new Node(100,40, null);
        int pendulum_length = 20;
        final int MAX_WIDTH = 200;
        final int MAX_HEIGHT = 200;



        public MyCanvas(){
            nodeList.add( new Node(50,50, anchor));
            // nodeList.add( new Node(150,50));


            this.setPreferredSize(new Dimension(MAX_WIDTH,MAX_HEIGHT));
            
            ActionListener clock = new ActionListener() {
                 @Override
                public void actionPerformed(ActionEvent evt) {
                    // Boid.moveAll();
                    repaint();
                    // tick += 1;
                }

               
                
            };

            new Timer(CLOCK_DELAY, clock).start();

        }


        @Override
        public void paint(Graphics g) {
            super.paint(g);

            Graphics2D m = (Graphics2D) g;  //Somehow get this so it isnt reinstantiating every frame?
            m.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);


            double[] pos = anchor.getPos();


            m.drawOval((int)pos[0], (int)pos[1], 5, 5 );



            double[] cm = new double[]{0,0};
            for(Node n : nodeList) {
                pos = n.getPos();
                cm[0] += pos[0];
                cm[1] += pos[1];


                m.drawOval((int)pos[0], (int)pos[1], 10, 10);
                n.fall(anchor);
            }
            cm[0] /= nodeList.size();
            cm[1] /= nodeList.size();
            m.drawOval((int)cm[0], (int)cm[1], 5, 5);
        }

    }