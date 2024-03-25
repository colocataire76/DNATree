public class Node {
    private boolean isLeaf;
    private String seq = null;
    private Integer level;
    private Node[] nodes;

    public Node(String e, int lvl){
        this.nodes = new Node[5];
        this.isLeaf = true;
        this.level = lvl;
        this.seq = e;
    }

    //Getters
    /**
     * @return {@code Node} at child A.
     */
    public Node getA() { return nodes[0]; }

    /**
     * @return {@code Node} at child C.
     */
    public Node getC() { return nodes[1]; }

    /**
     * @return {@code Node} at child G.
     */
    public Node getG() { return nodes[2]; }

    /**
     * @return {@code Node} at child T.
     */
    public Node getT() { return nodes[3]; }

    /**
     * @return {@code Node} at child $.
     */
    public Node get$() { return nodes[4]; }

    /**
     * @return {@code Integer} level of the {@code Node}.
     */
    public int getLevel() { return level; }

    /**
     * @return {@code String} sequence of current node.
     */
    public String getSeq() { return seq; }

    /**
     * @return {@code True} if {@code Node} is a leaf; {@code False} otherwise.
     */
    public boolean isLeaf(){ return isLeaf; }
    //Setters

    /**
     * Sets branch A to given {@code Node}.
     * @param node {@code Node} to insert.
     */
    public Node setA(Node node) { return nodes[0] = node; }

    /**
     * Sets branch C to given {@code Node}.
     * @param node {@code Node} to insert.
     */
    public Node setC(Node node) { return nodes[1] = node; }

    /**
     * Sets branch G to given {@code Node}.
     * @param node {@code Node} to insert.
     */
    public Node setG(Node node) { return nodes[2] = node; }

    /**
     * Sets branch T to given {@code Node}.
     * @param node {@code Node} to insert.
     */
    public Node setT(Node node) { return nodes[3] = node; }

    /**
     * Sets branch $ to given {@code Node}.
     * @param node {@code Node} to insert.
     */
    public Node set$(Node node) { return nodes[4] = node; }

    /**
     * Sets {@code String} sequence to the given {@code Node}.
     * @param s {@code String} to insert.
     */
    public void setSeq(String s) { seq = s; }

    public Node insert(String i, boolean last, int lvl){
        switch(i.charAt(0)){
            case 'A'->{
                isLeaf = false;
                level = null;
                if(last){
                    return nodes[4] = new Node(i, ++lvl);
                }
                else{
                    return nodes[0] = new Node(i, ++lvl);
                }
            }
            case 'C' ->{
                isLeaf = false;
                level = null;
                if(last){
                    return nodes[4] = new Node(i, ++lvl);
                }
                else{
                    return nodes[1] = new Node(i, ++lvl);
                }
            }
            case 'G' ->{
                isLeaf = false;
                level = null;
                if(last){
                    return nodes[4] = new Node(i, ++lvl);
                }
                else{
                    return nodes[2] = new Node(i, ++lvl);
                }
            }
            case 'T' ->{
                isLeaf = false;
                level = null;
                if(last){
                    return nodes[4] = new Node(i, ++lvl);
                }
                else{
                    return nodes[3] = new Node(i, ++lvl);
                }
            }
            default ->{
                System.out.println("Expected A, C, G, T; Actual: " + i.charAt(0));
                System.exit(1);
                return new Node(i, lvl);
            }
        }
    }

    @Override
    public String toString() { return seq; }
}
