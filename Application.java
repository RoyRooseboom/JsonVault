import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class Application {
    Scanner scanner = new Scanner(System.in);

    Path path = Paths.get(System.getProperty("user.home"), "Documents", "JsonVault.txt");

    ArrayList<Information> information = new ArrayList<Information>();

    private int menuOption;

    
    public void start() {
        System.out.println("This is a small demonstration of a command-line ");
        System.out.println("application that can store a Name and Last name in");
        System.out.println("a text file, and read that text file.");

        System.out.println();
        System.out.println();

        menu();
    }

    private void menu() {

        do{
            System.out.println("Press 1 to input new information.");
            System.out.println("Press 2 to view the file.");
            System.out.println("Press 3 to delete the file.");
            System.out.println("Press 0 to exit");

            try {
                menuOption = scanner.nextInt();
                scanner.nextLine(); // gets rid of the leftover newline
                System.out.println(); // just to make console look prettier.
            }
            catch(InputMismatchException e) {
                System.out.println();
                System.out.println("Something went wrong! \nPlease input a number.");
                System.out.println();
                scanner.nextLine();
                menu();
            }

            switch(menuOption) {
                case 1:
                    getInformation();
                    break;
                case 2:
                    showFile();
                    break;
                case 3:
                    deleteFile();
                    break;
                case 0:
                    System.out.println("Exiting the program.");
                    System.exit(0);
                    break;
                default:
                    System.out.println("\nInvalid option. Try again.");
                    break;
            }
        }
        while(menuOption !=0);
    }


    private void getInformation() {
        Information info = new Information();
        
        System.out.print("Please input your name: ");
        info.setName(scanner.nextLine());

        System.out.print("Please give us your last name: ");
        info.setLastName(scanner.nextLine());

        information.add(info);
        
        storeInformation(info);
    }

    private void storeInformation(Information info) {
        String content = String.format(
            "name: %s%nlastName: %s%n%n",
            info.getName(),
            info.getLastName()
        );

        try {
            Files.write(path, content.getBytes(), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            System.out.println("information added to the file. \n");
        }
        catch (IOException e) {
            e.printStackTrace();
            System.out.println("Something went wrong when trying to create a file!");
        }
    }

    private void showFile() {
        try {
            Files.lines(path).forEach(line -> System.out.println(line));
            System.out.println();
        }
        catch (IOException e) {
            System.out.println("Cannot read file.");
            System.out.println();
        }
    }

    private void deleteFile() {
		try {
            Files.delete(path);
            System.out.println("File has been deleted. \n");
        }
        catch (IOException e) {
            System.out.println("Failed to delete the file");
            System.out.println();
        }
    }
}
