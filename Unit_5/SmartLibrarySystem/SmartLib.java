import java.util.*;

abstract class Book {
    int id;
    String title;
    String author;
    boolean isAvailable = true;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    abstract void display();
}

class TextBook extends Book {
    String subject;

    TextBook(int id, String title, String author, String subject) {
        super(id, title, author);
        this.subject = subject;
    }

    void display() {
        System.out.println("TextBook: " + id + " " + title + " " + author +
                " Subject: " + subject + " Available: " + isAvailable);
    }
}

class Novel extends Book {
    String genre;

    Novel(int id, String title, String author, String genre) {
        super(id, title, author);
        this.genre = genre;
    }

    void display() {
        System.out.println("Novel: " + id + " " + title + " " + author +
                " Genre: " + genre + " Available: " + isAvailable);
    }
}

abstract class Member {
    int memberId;
    String name;

    Member(int memberId, String name) {
        this.memberId = memberId;
        this.name = name;
    }

    abstract void display();
}

class Student extends Member {
    String department;

    Student(int memberId, String name, String department) {
        super(memberId, name);
        this.department = department;
    }

    void display() {
        System.out.println("Student: " + memberId + " " + name + " Dept: " + department);
    }
}

class Faculty extends Member {
    String designation;

    Faculty(int memberId, String name, String designation) {
        super(memberId, name);
        this.designation = designation;
    }

    void display() {
        System.out.println("Faculty: " + memberId + " " + name + " " + designation);
    }
}

class Library {
    List<Book> books = new ArrayList<>();
    List<Member> members = new ArrayList<>();

    void addBook(Book book) {
        books.add(book);
        System.out.println("Book Added Successfully");
    }

    void addMember(Member member) {
        members.add(member);
        System.out.println("Member Added Successfully");
    }

    void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No Books Available");
            return;
        }
        for (Book b : books) {
            b.display();
        }
    }

    void displayMembers() {
        if (members.isEmpty()) {
            System.out.println("No Members Available");
            return;
        }
        for (Member m : members) {
            m.display();
        }
    }

    void borrowBook(int id) {
        for (Book b : books) {
            if (b.id == id && b.isAvailable) {
                b.isAvailable = false;
                System.out.println("Book Borrowed Successfully");
                return;
            }
        }
        System.out.println("Book Not Available");
    }

    void returnBook(int id) {
        for (Book b : books) {
            if (b.id == id) {
                b.isAvailable = true;
                System.out.println("Book Returned Successfully");
                return;
            }
        }
        System.out.println("Invalid Book ID");
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while (true) {
            try {
                System.out.println("\n LIBRARY MENU ");
                System.out.println("1.Add Book");
                System.out.println("2.Add Member");
                System.out.println("3.Display Books");
                System.out.println("4.Display Members");
                System.out.println("5.Borrow Book");
                System.out.println("6.Return Book");
                System.out.println("7.Exit");

                int choice = sc.nextInt();
                sc.nextLine(); // clear buffer

                switch (choice) {

                    case 1:
                        System.out.println("1.TextBook 2.Novel");
                        int type = sc.nextInt();
                        sc.nextLine();

                        System.out.println("Enter ID:");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.println("Enter Title:");
                        String title = sc.nextLine();

                        System.out.println("Enter Author:");
                        String author = sc.nextLine();

                        if (type == 1) {
                            System.out.println("Enter Subject:");
                            String subject = sc.nextLine();
                            library.addBook(new TextBook(id, title, author, subject));
                        } else {
                            System.out.println("Enter Genre:");
                            String genre = sc.nextLine();
                            library.addBook(new Novel(id, title, author, genre));
                        }
                        break;

                    case 2:
                        System.out.println("1.Student 2.Faculty");
                        int mtype = sc.nextInt();
                        sc.nextLine();

                        System.out.println("Enter ID:");
                        int mid = sc.nextInt();
                        sc.nextLine();

                        System.out.println("Enter Name:");
                        String name = sc.nextLine();

                        if (mtype == 1) {
                            System.out.println("Enter Department:");
                            String dept = sc.nextLine();
                            library.addMember(new Student(mid, name, dept));
                        } else {
                            System.out.println("Enter Designation:");
                            String des = sc.nextLine();
                            library.addMember(new Faculty(mid, name, des));
                        }
                        break;

                    case 3:
                        library.displayBooks();
                        break;

                    case 4:
                        library.displayMembers();
                        break;

                    case 5:
                        System.out.println("Enter Book ID:");
                        int borrowId = sc.nextInt();
                        library.borrowBook(borrowId);
                        break;

                    case 6:
                        System.out.println("Enter Book ID:");
                        int returnId = sc.nextInt();
                        library.returnBook(returnId);
                        break;

                    case 7:
                        System.out.println("Thank You");
                        System.exit(0);

                    default:
                        System.out.println("Invalid Choice!");
                }

            } catch (Exception e) {
                System.out.println("Invalid Input! Enter correct data.");
                sc.nextLine();
            }
        }
    }
}
