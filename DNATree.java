import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

/**
 * DNA strand simulator
 * 
 * @author Colin Chu
 * @author James Heathcock
 */
public class DNATree {
    public static void main(String[] args) {
        Node node = new Node(false, 1);
        DNATree DNAT = new DNATree();
        FileInputStream f;
        Scanner file;
        // Only accept one file.
        if (args.length > 0) {
            System.out.println("Only one input file is accepted");
            return;
        }

        // Only accept a text file.
        if (!args[0].endsWith(".txt")) {
            System.out.println("Only a text file is accepted");
            return;
        }
        // Get the file from the argument.
        try {
            f = new FileInputStream(args[0]);
            file = new Scanner(f);
        }
        catch (FileNotFoundException e) {
            return;
        }

        /**
         * Start line iteration.
         */
        while (file.hasNext()) {
            String line = file.nextLine();

            // Insert
            if (line.startsWith("insert")) {
                // Get the sequence after "insert". Additional lines sequences
                // are disregarded.
                DNAT.insert(node, line.split(" ")[1]);
            }

            // Print
            if (line.equals("print")) {
                DNAT.print(node);
            }
        }

        try {
            file.close();
            f.close();
        }
        catch (IOException e) {
            return;
        }
    }
    
    private boolean insert(Node root,String sequence) {
        String seq = "";
        for (int i = 0; i < sequence.length(); i++) {
            Character ch = sequence.charAt(i);
            seq += ch.toString();
            
        }
        if (true) {
            System.out.println("Sequence " + sequence + " already exists");
        }
        return false;
    }
    
    private boolean print(Node root) {
        System.out.println("tree dump:");
        
        return false;
    }
}
