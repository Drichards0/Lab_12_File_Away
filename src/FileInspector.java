import javax.swing.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

public class FileInspector
{
    public static void main(String[] args)
    {
        JFileChooser chooser = new JFileChooser(new File("src"));

        int result = chooser.showOpenDialog(null);

        if(result == JFileChooser.APPROVE_OPTION)
        {
            File selectedFile = chooser.getSelectedFile();

            int lineCount = 0;
            int wordCount = 0;
            int charCount = 0;

            try
            {
                List<String> lines = Files.readAllLines(selectedFile.toPath());

                System.out.println("File Contents:");
                System.out.println("--------------------------");

                for(String line : lines)
                {
                    System.out.println(line);

                    lineCount++;

                    if(!line.trim().isEmpty())
                    {
                        wordCount += line.trim().split("\\s+").length;
                    }

                    charCount += line.length();
                }

                System.out.println("\nSummary Report");
                System.out.println("--------------------------");
                System.out.println("File Name: " + selectedFile.getName());
                System.out.println("Number of Lines: " + lineCount);
                System.out.println("Number of Words: " + wordCount);
                System.out.println("Number of Characters: " + charCount);
            }
            catch(IOException e)
            {
                System.out.println("Error reading file: " + e.getMessage());
            }
        }
        else
        {
            System.out.println("No file selected.");
        }
    }
}
