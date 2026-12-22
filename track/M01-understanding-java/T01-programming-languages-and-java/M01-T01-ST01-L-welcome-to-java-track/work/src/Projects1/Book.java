package Projects1;

public class Book {
    int ID;
    String name;
    String author;
    double price;

    Book(int ID, String name, String author, double price) {
        this.ID = ID;
        this.name = name;
        this.author = author;
        this.price = price;
    }

    void display() {

        System.out.println("Book ID: " + ID);
        System.out.println("Book Name: " + name);
        System.out.println("Book Author: " + author);
        System.out.println("Book Price: " + price);
        System.out.println();
    }
}
