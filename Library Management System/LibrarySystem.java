import java.util.*;

public class LibrarySystem{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LinkedList<String> bookList = new LinkedList<>();

        int choice;

        while (true) {

            System.out.println("\nLibrary System");
            System.out.println("1 Add Book");
            System.out.println("2 View Books");
            System.out.println("3 Issue Book");
            System.out.println("4 Return Book");
            System.out.println("5 Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.print("Enter Book Name: ");
                String book = sc.nextLine();

                bookList.add(book);

                System.out.println("Book Added");

            }

            else if (choice == 2) {

                System.out.println("\nAvailable Books:");

                for (String b : bookList) {

                    System.out.println(b);
                }
            }

            else if (choice == 3) {

                System.out.print("Enter Book Name to Issue: ");
                String book = sc.nextLine();

                if (bookList.contains(book)) {

                    bookList.remove(book);
                    System.out.println("Book Issued");

                } else {

                    System.out.println("Book not available");
                }
            }

            else if (choice == 4) {

                System.out.print("Enter Book Name to Return: ");
                String book = sc.nextLine();

                bookList.add(book);

                System.out.println("Book Returned");
            }

            else if (choice == 5) {

                System.out.println("Exit");
                break;
            }

            else {

                System.out.println("Invalid Choice");
            }
        }
    }
}