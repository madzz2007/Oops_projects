class Book {
    String bookName;
    String author;
    int bookNum;

    
    Book(String bookName, String author, int bookNum) {
        this.bookName = bookName;
        this.author = author;
        this.bookNum = bookNum;
    }

    
    void displayDetails() {
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Book Number: " + bookNum);
        System.out.println("----------------------");
    }
}