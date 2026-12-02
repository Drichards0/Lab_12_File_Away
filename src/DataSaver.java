import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class DataSaver
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        ArrayList<String> records = new ArrayList<>();

        String again;

        do
        {
            System.out.print("First Name: ");
            String firstName = in.nextLine();

            System.out.print("Last Name: ");
            String lastName = in.nextLine();

            System.out.print("ID Number (6 digits): ");
            int id = Integer.parseInt(in.nextLine());
            String idNumber = String.format("%06d", id);

            System.out.print("Email: ");
            String email = in.nextLine();

            System.out.print("Year of Birth: ");
            int year = Integer.parseInt(in.nextLine());

            String record =
                    firstName + "," +
                            lastName + "," +
                            idNumber + "," +
                            email + "," +
                            year;

            records.add(record);

            System.out.print("Add another record? (Y/N): ");
            again = in.nextLine();

        } while(again.equalsIgnoreCase("Y"));

        System.out.print("Enter CSV file name: ");
        String fileName = in.nextLine() + ".csv";

        Path file = Paths.get("src", fileName);

        try
        {
            Files.write(file, records);

            System.out.println("File saved successfully!");
            System.out.println("Location: " + file.toAbsolutePath());
        }
        catch(IOException e)
        {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }
}