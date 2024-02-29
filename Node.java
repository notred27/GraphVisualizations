import java.util.ArrayList;

public class Node {
    private double x;
    private double y;
    private int size = 10;
    private double currentAngle;
    double time = 0;
    ArrayList<Node> connections = new ArrayList<Node>();

    public Node (double x, double y, Node anchor) {
        this.x = x;
        this.y = y;

        if (anchor != null){
            this.currentAngle = Math.atan(Math.abs(this.x - anchor.x) / Math.abs(this.y - anchor.y));
        }
    }

    public Node (double x, double y) {
        this.x = x;
        this.y = y;
        this.currentAngle = 0;
    }

    public int getSize() {
        return this.size;
    }

    public double[] getPos(){
        return new double[]{x,y};
    }

    public double getX(){
        return this.x;
    }

    public double getY(){
        return this.y;
    }

    public void fall(){
        this.y += 10;
    }

    public void shift(double xOff, double yOff) {
        this.x += xOff;
        this.y += yOff;
    }

    public void addConnection(Node n) {
        connections.add(n);
        this.size += 2;
        System.out.println("Added edge");
    }

    public void removeConnection(Node n) {
        connections.remove(n);
        this.size -= 2;

        System.out.println("removed edge");
    }

    public boolean containsEdge(Node n){
        return (connections.indexOf(n) == -1);
    }


    public void applyForces(Node o){
        if (o != this) {
            double[] pos2 = o.getPos();

            double d = Math.sqrt((this.x- pos2[0])* (this.x- pos2[0]) + (this.y - pos2[1]) * (this.y - pos2[1]));
            double angle = Math.atan2(pos2[1] - this.y, pos2[0] - this.x);
            double mag = (this.size / o.getSize());

            //Repelling Force
            if(d <= 30) {
                o.shift(mag * Math.cos(angle), mag * Math.sin(angle));
            }

            // Attracting Force
            if(o.connections.indexOf(this) != -1){
                if(d >= 40) {
                    o.shift(-mag * Math.cos(angle), -mag * Math.sin(angle));
                }
            }
        } 
    }


    public void fall(Node anchor){
        currentAngle *=  Math.cos(time);
        // if (this.x < anchor.x) {
        //     angle *= -1;
        // }
        // angle += 0.16;
        // System.out.println(angle);
        if (this.x <= anchor.x){
          this.x -= 0.01;
                  System.out.println(Math.round(Math.sin(currentAngle) * 20));

        
        } else {
            
        }

        time += 0.01;
        this.y = anchor.y + (int) Math.round(Math.cos(currentAngle) * 20);
        this.x = anchor.x + (int) Math.round(Math.sin(currentAngle) * 20);
        
        
        // currentAngle = startAngle * Math.cos(pulsation * time);
    }
}
