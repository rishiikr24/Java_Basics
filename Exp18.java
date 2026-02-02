class Book {
    String title;
    String author;
    double price;

    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    void displayInfo() {
        System.out.println("Book Details:");
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: ₹" + price);
    }
}

public class Exp18 {
    public static void main(String[] args) {
        Book book1 = new Book("The Alchemist", "Paulo Coelho", 499.99);
        Book book2 = new Book("Wings of Fire", "A.P.J. Abdul Kalam", 350.50);

        book1.displayInfo();
        System.out.println();
        book2.displayInfo();
    }
}