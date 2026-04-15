import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner S = new Scanner(System.in);

        System.out.print("Enter number of books: ");
        int n = S.nextInt();
        S.nextLine();

        Book[] books = new Book[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Enter Book details " + (i + 1) + ":");

            System.out.print("Enter Book Name: ");
            String bookName = S.nextLine();

            System.out.print("Enter Author: ");
            String author = S.nextLine();

            System.out.print("Enter Book Number: ");
            int bookNum = S.nextInt();
            S.nextLine();

            books[i] = new Book(bookName, author, bookNum);
        }

        System.out.println("\nLibrary Details:");
        for (int i = 0; i < n; i++) {
            books[i].displayDetails();
        }
    }
}