/**
 * DNA strand simulator
 *
 * @author Colin Chu
 * @author James Heathcock
 */
public class Tree {
    private Node root;
    private int height;

    /**
     * Creates new {@code Tree} object storing root {@code Node} and height.
     */
    public Tree(){
        root = null;
        height = 0;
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
        if(root == null){
            return root = n;
        }
        //Exits program if given value is a duplicate
        if(n.getSeq() != null) {
            if (n.getSeq().equals(val)) {
                System.out.println("Sequence " + val + " already exists at level " + lvl + ".");
                return n;
            }
        }

        //Checks if the subtree root is a leaf of the parent tree
        if(n.isLeaf()){
            //Inserts leaf node into '$' child node if the length of the leaf node's value is the same as its depth
            if(n.getSeq().length() == lvl){
                n.insert(n.getSeq(), true, lvl + 1);
                n.insert(val, false, lvl + 1);
                height = Math.max(lvl, height);
                return new Node(val, lvl + 1);
            }
            //Length of leaf node is different from height
            else{
                String temp = n.getSeq();
                n.insert(n.getSeq(), false, lvl + 1);
                height = Math.max(lvl, height);
                if ((lvl == 0) ? temp.charAt(lvl) == val.charAt(lvl) : temp.charAt(lvl - 1) == val.charAt(lvl - 1)) {
                    switch ((lvl == 0) ? temp.charAt(lvl) : temp.charAt(lvl - 1)) {
                        case 'A' -> {
                            return insert(n.getA(), val, lvl + 1);
                        }
                        case 'C' -> {
                            return insert(n.getC(), val, lvl + 1);
                        }
                        case 'G' -> {
                            return insert(n.getG(), val, lvl + 1);
                        }
                        case 'T' -> {
                            return insert(n.getT(), val, lvl + 1);
                        }
                    }
                }
                else n.insert(val, false, lvl + 1);
            }
        }
        //Root of subtree has at least 1 child node
        else{
            //Sets child node to given node if null; continues recursively otherwise
            switch((lvl == 0) ? val.charAt(lvl) : val.charAt(lvl - 1)){
                case 'A' -> {
                    if(n.getA() == null){
                        height = Math.max(lvl, height);
                        return n.insert(val, false, lvl + 1);
                    }
                    else{
                        return insert(n.getA(), val, lvl + 1);
                    }
                }
                case 'C' -> {
                    if(n.getC() == null){
                        height = Math.max(lvl, height);
                        return n.insert(val, false, lvl + 1);
                    }
                    else{
                        return insert(n.getC(), val, lvl + 1);
                    }
                }
                case 'G' -> {
                    if(n.getG() == null){
                        height = Math.max(lvl, height);
                        return n.insert(val, false, lvl + 1);
                    }
                    else{
                        return insert(n.getG(), val, lvl + 1);
                    }
                }
                case 'T' -> {
                    if(n.getT() == null){
                        height = Math.max(lvl, height);
                        return n.insert(val, false, lvl + 1);
                    }
                    else{
                        return insert(n.getT(), val, lvl + 1);
                    }
                }
            }
        }
        return new Node(val, lvl + 1);
    }

    /**
     * @return {@code Integer} height of {@code Tree}.
     */
    public int getHeight() { return height; }

    /**
     * @return Root {@code Node} of {@code Tree}.
     */
    public Node getRoot() { return root; }

    /**
     * Prints all value
     * @param n {@code Node} root of tree.
     */
    public void print(Node n, int depth){
        for(int x = 0; x < depth; x++){ System.out.print("\t"); }
        if(n == null){
            System.out.print("E\n");
            return;
        }
        //Node is internal
        if(n.getSeq() == null) {
            System.out.print("I\n");
            print(n.getA(), depth + 1);
            print(n.getC(), depth + 1);
            print(n.getG(), depth + 1);
            print(n.getT(), depth + 1);
            print(n.get$(), depth + 1);
        }
        //Node is leaf with value
        else{
            System.out.println(n);
        }
    }
}
