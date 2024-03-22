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
        
        while (file.hasNext()) {
            String line = file.nextLine();
            if (line.startsWith("insert")) {
                
            }
            
            if (line.equals("print")) {
                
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
}
