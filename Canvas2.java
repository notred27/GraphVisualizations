import javax.swing.JPanel;
import javax.swing.Timer;
import javax.swing.event.MouseInputListener;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import java.util.ArrayList;

// TODO When you shake the window, randomize the points and watch them rearange themselves

class Canvas2 extends JPanel implements MouseInputListener {

    private static final int CLOCK_DELAY = 10;
    ArrayList<Node> nodeList = new ArrayList<Node>();
    final int MAX_WIDTH = 200;
    final int MAX_HEIGHT = 200;
    final int SLOWDOWN = 20;
    double[] dragOffset = new double[] { 100, 100 };

    public Canvas2() {
        nodeList.add(new Node(150, 80));
        // nodeList.add( new Node(150,50));
        // nodeList.add( new Node(100,100));
        // nodeList.add( new Node(150,50));
        addMouseListener(this);
        addMouseMotionListener(this);

        this.setPreferredSize(new Dimension(MAX_WIDTH, MAX_HEIGHT));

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

    public double[] getCM() {
        double[] pos;
        double[] cm = new double[] { 0, 0 };
        int totalWeight = 0;
        for (Node n : nodeList) {
            pos = n.getPos();
            cm[0] += pos[0] * n.getSize();
            cm[1] += pos[1] * n.getSize();
            totalWeight += n.getSize();
        }

        cm[0] /= totalWeight;
        cm[1] /= totalWeight;
        return cm;
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        Graphics2D m = (Graphics2D) g; // Somehow get this so it isnt reinstantiating every frame?
        m.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        double[] pos;
        double[] pos2;

        double[] cm = getCM();

        // Offset values for moving the canvas and converging camera on the cm
        double xShift = ((MAX_WIDTH / 2) - cm[0]) / SLOWDOWN;
        double yShift = ((MAX_HEIGHT / 2) - cm[1]) / SLOWDOWN;

        dragOffset[0] += ((MAX_WIDTH / 2) - dragOffset[0]) / SLOWDOWN;
        dragOffset[1] += ((MAX_HEIGHT / 2) - dragOffset[1]) / SLOWDOWN;

        // Draw the current cm point (tmp)
        m.setColor(Color.red);
        m.drawOval((int) cm[0] - 1, (int) cm[1] - 1, 2, 2);
        m.setColor(Color.black);

        for (Node n : nodeList) {
            pos = n.getPos();
            n.shift(xShift, yShift);

            // Apply forces to surrounding nodes
            for (Node o : nodeList) {
                n.applyForces(o);
            }

            pos = n.getPos();

            // Draw the node
            m.drawOval((int) (pos[0] + dragOffset[0] - (MAX_WIDTH / 2) - n.getSize() / 2),
                    (int) (pos[1] + dragOffset[1] - (MAX_HEIGHT / 2) - n.getSize() / 2), n.getSize(), n.getSize());

            // Draw edge lines
            for (Node o : n.connections) {

                pos2 = o.getPos();

                m.drawLine((int) (pos[0] + dragOffset[0] - (MAX_WIDTH / 2)),
                        (int) (pos[1] + dragOffset[1] - (MAX_HEIGHT / 2)),
                        (int) (pos2[0] + dragOffset[0] - (MAX_WIDTH / 2)),
                        (int) (pos2[1] + dragOffset[1] - (MAX_HEIGHT / 2)));
            }
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
  

        if (!makeConnection) {
            nodeList.add(new Node(e.getX(), e.getY()));
        }
    }

    boolean makeConnection = false;
    Node from = null;
    Node to = null;

    @Override
    public void mousePressed(MouseEvent e) {

        double[] pos;
        for (Node n : nodeList) {
            pos = n.getPos();

            if (pos[0] - n.getSize() / 2 <= e.getX() && pos[0] + n.getSize() - n.getSize() / 2 >= e.getX()) {
                if (pos[1] - n.getSize() / 2 <= e.getY() && pos[1] + n.getSize() - n.getSize() / 2 >= e.getY()) {

                    System.out.println("clicked point)");
                    makeConnection = true;
                    from = n;
                }
            }
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (makeConnection) {
            double[] pos;
            for (Node n : nodeList) {
                pos = n.getPos();

                if (pos[0] - n.getSize() / 2 <= e.getX() && pos[0] + n.getSize() - n.getSize() / 2 >= e.getX()) {
                    if (pos[1] - n.getSize() / 2 <= e.getY() && pos[1] + n.getSize() - n.getSize() / 2 >= e.getY()) {

                        System.out.println("clicked point)");
                        makeConnection = true;
                        to = n;
                    }
                }
            }

            if (to != null && from != null) {
                if (to.containsEdge(from)) {
                    to.addConnection(from);
                    from.addConnection(to);
                } else {
                    to.removeConnection(from);
                    from.removeConnection(to);
                }

            }
            to = null;
            from = null;
            makeConnection = false;
        }
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        // TODO Auto-generated method stub
        // throw new UnsupportedOperationException("Unimplemented method
        // 'mouseEntered'");
    }

    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub
        // throw new UnsupportedOperationException("Unimplemented method
        // 'mouseExited'");
    }

    @Override
    public void mouseDragged(MouseEvent e) {

        if (!makeConnection) {
            dragOffset[0] = e.getX();
            dragOffset[1] = e.getY();
        }

    }

    @Override
    public void mouseMoved(MouseEvent e) {
        // TODO Auto-generated method stub
        // throw new UnsupportedOperationException("Unimplemented method 'mouseMoved'");
    }

}