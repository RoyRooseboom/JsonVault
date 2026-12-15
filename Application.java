import java.util.InputMismatchException;
import java.util.Scanner;

public class Application {
    Scanner scanner = new Scanner(System.in);

    private String name;
    private String lastName;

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
        System.out.println("Press 1 to input new information.");
        System.out.println("Press 2 to view the file.");
        System.out.println("Press 0 to exit");

        try{
            menuOption = scanner.nextInt();
        }
        catch(InputMismatchException e) {
            System.out.println();
	    	System.out.println("Something went wrong!! \nPlease input a number.");
	    	System.out.println();
            menu();
        }

        switch(menuOption)
        {
            case 1:
                getInformation();
                break;
            case 2:
                break;
            case 0:
                System.out.println("Exiting the program.");
                System.exit(0);
                break;
        }
    }


    private void getInformation() {
        System.out.print("Please input your name: ");
        name = scanner.nextLine();

        System.out.print("Please give us your last name: ");
        lastName = scanner.nextLine();

    }
}
