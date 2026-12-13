import java.util.ArrayList;

public class polar_node {
    int level;
    double angle;
    String label;   //maybe change this to char to optimize?
    polar_node parent;
    Boolean isTerminal;
    polar_node root;
    ArrayList<polar_node> children = new ArrayList<polar_node>();


    static ArrayList<Integer> levels = new ArrayList<Integer>();

    static ArrayList<polar_node> leaves = new ArrayList<polar_node>();
    // TODO  CHANGE STATIC BEHAVIOR TO BE PART OF TRIE CLASS, NOT HERE
    

     

    public polar_node(int level, double angle, String label){
        this.level = level;
        this.angle = angle * Math.PI/180;   // Converts degrees to radians
        this.label = label;
        this.parent = null;
        this.root = this;
        this.isTerminal = true;

        levels.add(1);

        leaves.add(this);

    }

    public polar_node(int level, double angle, String label, polar_node parent, Boolean isTerminal){
        this.level = level;
        this.angle = angle * Math.PI/180;   // Converts degrees to radians
        this.label = label;
        this.parent = parent;
        // this.root = this;
        this.isTerminal = isTerminal;

        if(isTerminal){
            leaves.add(this);
        }

        if (levels.size() > level){
            levels.set(level, levels.get(level) + 1);
        } else {
            levels.add(1);
        }
    }


    public void insert(String word) {

        if (word.isEmpty()){
            return;
        }

        for (polar_node child:this.children){
            if (word.substring(0, 1).equals(child.label)){
                insert_helper(word.substring(1), child);
                return;
            } 
        }

        polar_node new_child = new polar_node(root.level + 1, root.angle + 40 * root.children.size(), word.substring(0, 1), this, word.length() == 1 );
        root.children.add(new_child);
        insert_helper(word.substring(1), new_child);
    }


    public void insert_helper(String word, polar_node root) {
        if (word.isEmpty()){
            return;
        }

        for (polar_node child:root.children){
            if (word.substring(0, 1).equals(child.label)){
                insert_helper(word.substring(1), child);
                return;
            } 
        }

        polar_node new_child = new polar_node(root.level + 1, 180 / Math.PI * root.angle + 20 / root.level * root.children.size(), word.substring(0, 1), root, word.length() == 1 );
        root.children.add(new_child);
        insert_helper(word.substring(1), new_child);
    }



    public void distribute_branches(){
        for(int i = 0; i < root.children.size(); i++){
            root.children.get(i).angle = ((360 / levels.get(1)) * i)  * Math.PI / 180;
            root.children.get(i).distribute_child_branches(2);
        }
    }

    private void distribute_child_branches(int level){
        for(int i = 0; i < this.children.size(); i++){
            this.children.get(i).angle = this.angle +  ((360/ level / levels.get(level)) * i)  * Math.PI / 180;
            this.children.get(i).distribute_child_branches(level + 1);
        }
    }

    public void adjust_angle(double angle) {
        for(int i  = 0; i < root.children.size(); i++) {
            root.children.get(i).angle += angle;
            root.children.get(i).adjust_angle_call(angle);
        }
        
    }

    private void adjust_angle_call(double angle) {
        for(int i  = 0; i < this.children.size(); i++) {
            this.children.get(i).angle += angle;
            this.children.get(i).adjust_angle_call(angle);

        }
        
    }
}
