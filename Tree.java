public class Tree {
    private Node root;
    private int height;

    public Tree(){
        root = null;
        height = -1;
    }

    /**
     * Inserts a {@code Node} into the given sequence tree.
     * @param n Root {@code Node} of tree (subtree for recursion).
     * @param val {@code String} to insert into tree.
     * @param lvl {@code Integer} to start at (will break if not 0).
     * @return Inserted {@code Node}.
     */
    public Node insert(Node n, String val, int lvl){
        //Sets root if tree is empty
        if(root.isLeaf()){
            height = 0;
            return root = n;
        }
        //Exits program if given value is a duplicate
        if(n.getSeq().equals(val)){
            System.out.println("Sequence " + val + " already exists at level" + lvl + ".");
            System.exit(1);
        }

        //Checks if the subtree root is a leaf of the parent tree
        if(n.isLeaf()){
            //Inserts leaf node into '$' child node if the length of the leaf node's value is the same as its depth
            if(n.getSeq().length() == lvl){
                n.insert(n.getSeq(), true, ++lvl);
                n.insert(val, false, ++lvl);
                return new Node(val, ++lvl);
            }
            //Length of leaf node is different from height
            else{
                if(n.getSeq().charAt(--lvl) == val.charAt(--lvl)) {
                    n.insert(n.getSeq(), false, ++lvl);
                    switch (n.getSeq().charAt(--lvl)) {
                        case 'A' -> {
                            return insert(n.getA(), val, ++lvl);
                        }
                        case 'C' -> {
                            return insert(n.getC(), val, ++lvl);
                        }
                        case 'G' -> {
                            return insert(n.getG(), val, ++lvl);
                        }
                        case 'T' -> {
                            return insert(n.getT(), val, ++lvl);
                        }
                    }
                }
            }
        }
        //Root of subtree has at least 1 child node
        else{
            //Sets child node to given node if null; continues recursively otherwise
            switch(val.charAt(--lvl)){
                case 'A' -> { return (n.getA() == null) ? n.insert(val, false, ++lvl) : insert(n.getA(), val, ++lvl); }
                case 'C' -> { return (n.getC() == null) ? n.insert(val, false, ++lvl) : insert(n.getC(), val, ++lvl); }
                case 'G' -> { return (n.getG() == null) ? n.insert(val, false, ++lvl) : insert(n.getG(), val, ++lvl); }
                case 'T' -> { return (n.getT() == null) ? n.insert(val, false, ++lvl) : insert(n.getT(), val, ++lvl); }
            }
        }
        return new Node(val, ++lvl);
    }

    /**
     * @return {@code Integer} height of tree.
     */
    public int getHeight() { return height; }

    public void print(){

    }
}
