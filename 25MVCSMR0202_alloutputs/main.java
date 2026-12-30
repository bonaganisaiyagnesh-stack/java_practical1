package practical_qus;


public class main {
    public static void main(String[] args) {
        Book book1 = new Book();                                         // Default constructor
        Book book2 = new Book("Clean Code", "Robert C. Martin");          // Overloaded (2 args)
        Book book3 = new Book("Atomic Habits", "James Clear", 499.0);     // Overloaded (3 args)
        Book book4 = new Book("Effective Java", "Joshua Bloch", 899.5, 416); // Parameterized (4 args)

        book1.displayInfo();
        book2.displayInfo();
        book3.displayInfo();
        book4.displayInfo();
    }
}
