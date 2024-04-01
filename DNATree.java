import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * DNA Sequence Tree.
 * 
 * @author Colin Chu
 * @author James Heathcock
 */
public class DNATree {
    private Node root;
    private int height;

    /**
     * Creates a new {@code Tree} object storing the root {@code node} and tree
     * height.
     */
    private DNATree() {
        root = null;
        height = 0;
    }


    // Main Statement
    public static void main(String[] args) {
        DNATree tree = new DNATree();
        if (args.length == 0) {
            System.out.println("No file given");
            System.exit(1);
        }
        // Checks if filetype is a text file with extension '.txt'.
        else if (args.length == 1 && !(args[0]).endsWith(".txt")) {
            /*
             * Prints "Filetype not supported." if given file has no specified
             * format;
             * prints "Filetype (extension) not supported." otherwise.
             */
            System.out.println("Filetype " + ((args[0].charAt(args[0].length()
                - 4) == '.')
                    ? args[0].substring(args[0].length() - 4) + " "
                    : "") + "not supported.");
            System.exit(1);
        }
        else if (args.length >= 2) {
            System.out.println("More than 2 files not supported");
            System.exit(1);
        }
        Scanner filein;
        try {
            filein = new Scanner(new File(args[0]));
        }
        catch (FileNotFoundException e) {
            return;
        }
        while (filein.hasNext()) {
            String seq = filein.nextLine();
            String[] command = seq.split(" ");
            if (command.length == 2 && command[0].equals("insert")) {
                // Creates a new node if there is no root node; fetches root
                // node otherwise.
                Node node = tree.insert(((tree.getRoot() == null)
                    ? new Node(command[1], 0)
                    : tree.getRoot()), command[1], 0);
                // Prints "Sequence (s) inserted at (depth)." if successful;
                // prints "Sequence (s) already exists." otherwise.
                System.out.println("Sequence " + command[1] + ((node
                    .getSeq() != null && node.getLevel() != -1)
                        ? " inserted at " + node.getLevel()
                        : " already exists") + ".");
            }
            else if (command.length == 1 && command[0].equals("print")) {
                System.out.println("tree dump:");
                if (tree.getRoot() == null)
                    System.out.println();
                else if (tree.getHeight() == 0)
                    System.out.println(tree.getRoot() + "\n");
                else
                    tree.print(tree.getRoot(), "");
            }
        }
        filein.close();
    }


    /**
     * Inserts a {@code Node} into the given sequence tree.
     * 
     * @param n
     *            Root {@code Node} of tree.
     * @param val
     *            {@code String} to insert into tree.
     * @param lvl
     *            {@code Integer} depth of given {@code Node}.
     * @return inserted {@code Node} if successfully inserted; .
     */
    private Node insert(Node n, String val, int lvl) {
        // Sets root if tree is empty
        if (root == null)
            return root = n;
        // Returns new Node with value 'null' and depth -1 if given value is a
        // duplicate.
        if (n.getSeq() != null) {
            if (n.getSeq().equals(val))
                return new Node(null, -1);
        }
        else {
            if (n.get$() != null) {
                if (n.get$().getSeq() != null && (n.get$().getSeq()).equals(
                    val))
                    return new Node(null, -1);
            }
        }

        // Checks if the subtree root is a leaf of the parent tree
        if (n.isLeaf()) {
            // Inserts leaf node into '$' child node if the length of the leaf
            // node's value is the same as its depth
            if (n.getSeq().length() == lvl) {
                n.insert(n.getSeq(), true, lvl + 1);
                n.insert(val, false, lvl + 1);
                height = Math.max(lvl, height);
                return new Node(val, lvl + 1);
            }
            // Length of leaf node is different from height
            else {
                String temp = n.getSeq();
                n.insert(n.getSeq(), false, lvl + 1);
                height = Math.max(lvl, height);
                if (temp.charAt(lvl) == val.charAt(lvl)) {
                    switch ((lvl == 0)
                        ? temp.charAt(lvl)
                        : temp.charAt(lvl - 1)) {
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
                else
                    n.insert(val, false, lvl + 1);
            }
        }
        // Root of subtree has at least 1 child node
        else {
            // Sets child node to given node if null; continues recursively
            // otherwise
            switch (val.charAt(lvl)) {
                case 'A' -> {
                    if (n.getA() == null) {
                        height = Math.max(lvl, height);
                        return n.insert(val, false, lvl + 1);
                    }
                    else {
                        return insert(n.getA(), val, lvl + 1);
                    }
                }
                case 'C' -> {
                    if (n.getC() == null) {
                        height = Math.max(lvl, height);
                        return n.insert(val, false, lvl + 1);
                    }
                    else {
                        return insert(n.getC(), val, lvl + 1);
                    }
                }
                case 'G' -> {
                    if (n.getG() == null) {
                        height = Math.max(lvl, height);
                        return n.insert(val, false, lvl + 1);
                    }
                    else {
                        return insert(n.getG(), val, lvl + 1);
                    }
                }
                case 'T' -> {
                    if (n.getT() == null) {
                        height = Math.max(lvl, height);
                        return n.insert(val, false, lvl + 1);
                    }
                    else {
                        return insert(n.getT(), val, lvl + 1);
                    }
                }
                default -> {
                    System.out.println("\nException at Sequence " + val
                        + "\nExpected A, C, G, T. Received: " + val.charAt(
                            lvl));
                    System.exit(1);
                }
            }
        }
        return new Node(null, -1);
    }


    /**
     * @return {@code Integer} height of {@code Tree}.
     */
    private int getHeight() {
        return height;
    }


    /**
     * @return Root {@code Node} of {@code Tree}.
     */
    private Node getRoot() {
        return root;
    }


    /**
     * Prints all sequences in the {@code Tree}.
     * 
     * @param n
     *            {@code Node} root of tree.
     * @param depth
     *            {@code String} tab depth of tree.
     */
    private void print(Node n, String depth) {
        // Node has no value
        if (n == null) {
            System.out.print(depth + "E\n");
            return;
        }
        // Node is internal
        if (n.getSeq() == null) {
            System.out.print(depth + "I\n");
            print(n.getA(), depth + "\t");
            print(n.getC(), depth + "\t");
            print(n.getG(), depth + "\t");
            print(n.getT(), depth + "\t");
            print(n.get$(), depth + "\t");
        }
        // Node is leaf with value
        else {
            System.out.println(depth + n);
        }
    }
}
