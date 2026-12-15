import java.util.Scanner;

public class Application {
    Scanner scanner = new Scanner(System.in);

    private String name;
    private String lastName;

    public void start() {
        System.out.println("This is a small demonstration of a command-line,");
        System.out.println("application that can store a Name and Last name in,");
        System.out.println("a text file, and read that text file.");
    }

    public void getInformation() {
        System.out.print("Please input your name: ");
        name = scanner.nextLine();

        System.out.print("Please give us your last name: ");
        lastName = scanner.nextLine();

    }
}
