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
    private Node getA() { return nodes[0]; }

    /**
     * @return {@code Node} at child C.
     */
    private Node getC() { return nodes[1]; }

    /**
     * @return {@code Node} at child G.
     */
    private Node getG() { return nodes[2]; }

    /**
     * @return {@code Node} at child T.
     */
    private Node getT() { return nodes[3]; }

    /**
     * @return {@code Node} at child $.
     */
    private Node get$() { return nodes[4]; }

    /**
     * @return {@code Integer} level of the {@code Node}.
     */
    private int getLevel() { return level; }

    /**
     * @return {@code String} sequence of current node
     */
    private String getSeq() { return seq; }

    //Setters

    /**
     * Sets branch A to given {@code Node}.
     * @param node {@code Node} to insert.
     */
    private Node setA(Node node) { return nodes[0] = node; }

    /**
     * Sets branch C to given {@code Node}.
     * @param node {@code Node} to insert.
     */
    private Node setC(Node node) { return nodes[1] = node; }

    /**
     * Sets branch G to given {@code Node}.
     * @param node {@code Node} to insert.
     */
    private Node setG(Node node) { return nodes[2] = node; }

    /**
     * Sets branch T to given {@code Node}.
     * @param node {@code Node} to insert.
     */
    private Node setT(Node node) { return nodes[3] = node; }

    /**
     * Sets branch $ to given {@code Node}.
     * @param node {@code Node} to insert.
     */
    private Node set$(Node node) { return nodes[4] = node; }

    /**
     * Sets {@code String} sequence to the given {@code Node}.
     * @param s {@code String} to insert.
     */
    private void setSeq(String s) { seq = s; }

    /**
     * Inserts a given {@code String} sequence into tree sorted {A, C, G, T, $} with $ representing a node with the same sequence as its path.
     * @param root {@code Node} root of the tree.
     * @param e {@code String} sequence to be inserted.
     * @param lvl 0
     * @return {@code Node}.
     */
    public Node insert(Node root, String e, int lvl) {
        String value = (e.length() == lvl + 1) ? e : e.substring(lvl, lvl+1);
        if(value.length() > 1) return set$(new Node(value, lvl));
        switch (value) {
            case "A" -> {
                try {
                    if (root.getA() == null) {
                        isLeaf = false;
                        setSeq(null);
                        return root.setA(new Node(e, lvl));
                    }
                }
                catch(NullPointerException npe){ //Nodes array is null
                    isLeaf = false;
                    setSeq(null);
                    return root.setA(new Node(e, lvl));
                }
                return root.setA(insert(root.getA(), e, ++lvl));
            }
            case "C" -> {
                try {
                    if (root.getC() == null) {
                        isLeaf = false;
                        setSeq(null);
                        return root.setC(new Node(e, lvl));
                    }
                }
                catch(NullPointerException npe){
                    isLeaf = false;
                    setSeq(null);
                    root.setC(new Node(e, lvl));
                    return root;
                }
                seq = null;
                return root.setC(insert(root.getC(), e, ++lvl));
            }
            case "G" -> {
                try {
                    if (root.getG() == null) {
                        isLeaf = false;
                        setSeq(null);
                        return root.setG(new Node(e, lvl));
                    }
                }
                catch(NullPointerException npe){
                    isLeaf = false;
                    setSeq(null);
                    return root.setA(new Node(e, lvl));
                }
                //If False
                seq = null;
                return root.setC(insert(root.getG(), e, ++lvl));
            }
            case "T" -> {
                try {
                    if (root.getT() == null) {
                        isLeaf = false;
                        setSeq(null);
                        return root.setT(new Node(e, lvl));
                    }
                }
                catch(NullPointerException npe){
                    isLeaf = false;
                    setSeq(null);
                    return root.setA(new Node(e, lvl));
                }
                seq = null;
                return root.setT(insert(root.getT(), e, ++lvl));
            }
            default -> {
                System.out.println("Expected A, C, G, T; Received " + value + " in " + e + ".");
                System.exit(1);
            }
        }
        return root;
    }

    public void print(){
    }
}
