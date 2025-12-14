import javax.swing.JFileChooser;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Lab_12_File_Away {

    public static void main(String[] args) {

        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(null);

        if (result != JFileChooser.APPROVE_OPTION) {
            System.out.println("No file selected. Program ending.");
            return;
        }

        File selectedFile = chooser.getSelectedFile();

        int lineCount = 0;
        int spaceCount = 0;
        int wordCount = 0;
        int charCount = 0;

        try {
            Scanner fileScanner = new Scanner(selectedFile);

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                lineCount++;

                System.out.println(lineCount + ": " + line);

                charCount += line.length();

                for (int i = 0; i < line.length(); i++) {
                    if (line.charAt(i) == ' ') {
                        spaceCount++;
                    }
                }

                if (!line.trim().isEmpty()) {
                    wordCount += spaceCount + 1;
                }
            }

            fileScanner.close();

            System.out.println("\n----- File Summary -----");
            System.out.println("Lines: " + lineCount);
            System.out.println("Spaces: " + spaceCount);
            System.out.println("Words: " + wordCount);
            System.out.println("Characters: " + charCount);

        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found.");
        }
    }
}
