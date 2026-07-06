import java.util.Scanner;

public class LibraryManagement {

    static Scanner sc = new Scanner(System.in);

    static String[] books = new String[100];
    static String[] authors = new String[100];
    static boolean[] issued = new boolean[100];
    static int count = 0;

    public static void main(String[] args) {

        login();

        while (true) {

            System.out.println("\n===== DIGITAL LIBRARY MANAGEMENT =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Logout");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addBook();
                    break;

                case 2:
                    viewBooks();
                    break;

                case 3:
                    searchBook();
                    break;

                case 4:
                    issueBook();
                    break;

                case 5:
                    returnBook();
                    break;

                case 6:
                    System.out.println("Logged Out Successfully.");
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }

    static void login() {

        String username;
        String password;

        System.out.println("===== LOGIN =====");

        while (true) {

            System.out.print("Username: ");
            username = sc.nextLine();

            System.out.print("Password: ");
            password = sc.nextLine();

            if (username.equals("admin") && password.equals("1234")) {
                System.out.println("Login Successful!");
                break;
            } else {
                System.out.println("Invalid Username or Password.");
            }
        }
    }

    static void addBook() {

        System.out.print("Enter Book Name: ");
        books[count] = sc.nextLine();

        System.out.print("Enter Author Name: ");
        authors[count] = sc.nextLine();

        issued[count] = false;

        count++;

        System.out.println("Book Added Successfully.");
    }

    static void viewBooks() {

        if (count == 0) {
            System.out.println("No Books Available.");
            return;
        }

        System.out.println("\n----- BOOK LIST -----");

        for (int i = 0; i < count; i++) {

            System.out.println((i + 1) + ". " + books[i]
                    + " | Author: " + authors[i]
                    + " | Status: "
                    + (issued[i] ? "Issued" : "Available"));
        }
    }

    static void searchBook() {

        System.out.print("Enter Book Name: ");
        String search = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (books[i].equalsIgnoreCase(search)) {

                System.out.println("Book Found");
                System.out.println("Book: " + books[i]);
                System.out.println("Author: " + authors[i]);
                System.out.println("Status: " + (issued[i] ? "Issued" : "Available"));

                found = true;
            }
        }

        if (!found) {
            System.out.println("Book Not Found.");
        }
    }

    static void issueBook() {

        System.out.print("Enter Book Name: ");
        String name = sc.nextLine();

        for (int i = 0; i < count; i++) {

            if (books[i].equalsIgnoreCase(name)) {

                if (!issued[i]) {
                    issued[i] = true;
                    System.out.println("Book Issued Successfully.");
                } else {
                    System.out.println("Book Already Issued.");
                }

                return;
            }
        }

        System.out.println("Book Not Found.");
    }

    static void returnBook() {

        System.out.print("Enter Book Name: ");
        String name = sc.nextLine();

        for (int i = 0; i < count; i++) {

            if (books[i].equalsIgnoreCase(name)) {

                if (issued[i]) {
                    issued[i] = false;
                    System.out.println("Book Returned Successfully.");
                } else {
                    System.out.println("Book Was Not Issued.");
                }

                return;
            }
        }

        System.out.println("Book Not Found.");
    }
}