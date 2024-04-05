public class Node {
    private boolean isLeaf;
    private String seq;
    private Integer level;
    private Node[] nodes;

    /**
     * Creates a {@code Node}. {@code Node} contains the level in the
     * {@code Tree} and sequence if it is a leaf;
     * sequence and level are {@code null} otherwise.
     *
     * @param e
     *            DNA sequence. {@code String} input allowing A, C, G, T; null
     *            if {@code Node} is not a leaf.
     * @param lvl
     *            Depth of node. {@code Integer} if {@code Node} is a leaf; null
     *            otherwise.
     */
    public Node(String e, int lvl){
        this.nodes = new Node[5];
        this.isLeaf = true;
        this.level = lvl;
        this.seq = e;
    }


    // Getters
    /**
     * @return {@code Node} at child A.
     */
    public Node getA() {
        return nodes[0];
    }


    /**
     * @return {@code Node} at child C.
     */
    public Node getC() {
        return nodes[1];
    }


    /**
     * @return {@code Node} at child G.
     */
    public Node getG() {
        return nodes[2];
    }


    /**
     * @return {@code Node} at child T.
     */
    public Node getT() {
        return nodes[3];
    }


    /**
     * @return {@code Node} at child $.
     */
    public Node get$() {
        return nodes[4];
    }


    /**
     * @return {@code int} level of the {@code Node}.
     */
    public int getLevel() {
        return level;
    }


    /**
     * @return {@code String} sequence of current node.
     */
    public String getSeq() {
        return seq;
    }


    /**
     * @return {@code True} if {@code Node} is a leaf; {@code False} otherwise.
     */
    public boolean isLeaf() {
        return isLeaf;
    }


    /**
     * Inserts the given value into appropriate child {@code Node} and sets the
     * depth (level) to {@code null}.
     *
     * @param i
     *            {@code String} value to insert.
     * @param last
     *            {@code true} will append to '$' child {@code Node} as a new
     *            {@code Node}; {@code false} will append the value to the
     *            relative child {@code Node} as a new {@code Node}.
     * @param lvl
     *            {@code Integer} depth of {@code Node}.
     * @return Inserted value as new {@code Node}.
     */
    public Node insert(String i, boolean last, int lvl){
        switch((i.length() <= lvl) ? i.charAt(i.length() - 1) : i.charAt(lvl - 1)){
            case 'A'->{
                seq = null;
                isLeaf = false;
                level = null;
                if(last){
                    return nodes[4] = new Node(i, lvl);
                }
                else{
                    return nodes[0] = new Node(i, lvl);
                }
            }
            case 'C' ->{
                seq = null;
                isLeaf = false;
                level = null;
                if(last){
                    return nodes[4] = new Node(i, lvl);
                }
                else{
                    return nodes[1] = new Node(i, lvl);
                }
            }
            case 'G' ->{
                seq = null;
                isLeaf = false;
                level = null;
                if(last){
                    return nodes[4] = new Node(i, lvl);
                }
                else{
                    return nodes[2] = new Node(i, lvl);
                }
            }
            case 'T' ->{
                seq = null;
                isLeaf = false;
                level = null;
                if(last){
                    return nodes[4] = new Node(i, lvl);
                }
                else{
                    return nodes[3] = new Node(i, lvl);
                }
            }
            default ->{
                System.out.println("\nException at Sequence " + i + "\nExpected A, C, G, T. Received: " + i.charAt(lvl-1));
                System.exit(1);
            }
        }
        return new Node(null, -1);
    }
    
    
    // Prints only the given Node's sequence
    @Override
    public String toString() {
        return seq;
    }
}
