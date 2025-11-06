import java.util.Scanner;

public class LibraryApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("1. Add Book\n2. View Books\n3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Adding Book...");
                    break;
                case 2:
                    System.out.println("Displaying Books...");
                    break;
            }
        } while (choice != 3);
    }
}
3