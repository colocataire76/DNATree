
public class Node {
    private boolean isLeaf;
    private String seq = "E";
    private Integer level;
    private Node[] nodes;
    
    public Node(boolean il, Integer lv) {
        isLeaf = il;
        if (isLeaf)
            level = lv;
        else
            nodes = new Node[5];
        
    }
    
    
}
