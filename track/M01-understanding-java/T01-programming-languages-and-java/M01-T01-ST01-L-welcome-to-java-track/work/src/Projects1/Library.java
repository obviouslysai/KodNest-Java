package Projects1;

public class Library {
    public static void main(String[] args) {
        Book b1 = new Book(1, "F-Rank Hunter", "Kim Min joo", 459);
        Book b2 = new Book(2, "Naruto", "kishimito", 999);
        Book b3 = new Book(3, "Aakashamlo Oka Thaara", "Naani", 1499);
        b1.display();
        b2.display();
        b3.display();
        double total = b1.price + b2.price + b3.price;
        System.out.println("All books Total Price: " + total);
    }
}
