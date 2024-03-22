/**
 * A node class tweaked for DNATree.
 * 
 * @author Colin Chu
 * @author James Heathcock
 */
public class Node {
    private boolean isLeaf;
    private String seq = null;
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
