// Task 6 (Part B - Lesson 2)
// TODO: write the main method.

public class Main {

    //  1. Create the book with a constructor: Java Basics by Suda, 2024, isbn 978-0001
    public static void main(String[] args) {
        Book b = new Book();
        b.title = "Java Basics";
        b.author = "Suda";
        b.year = 2024;
        b.printInfo();

    }

    //  2. Create shop "Campus Store" and add 3 products (use constructors, no dot assignment):
    //       P001 Notebook 59.5, stock 20
    //       P002 Pen      15.0, stock 50
    //       P003 Bag     250.0, stock 2
    //  3. Print the book's printInfo(), then P001's printInfo(), then the shop's printSummary()
}
