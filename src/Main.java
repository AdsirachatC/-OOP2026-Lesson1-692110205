// Task 6 (Part B - Lesson 2)
// TODO: write the main method.

public class Main {

    public static void main(String[] args) {
        // 1. Create the book with a constructor: Java Basics by Suda, 2024, isbn 978-0001
        Book book = new Book("978-0001", "Java Basics", "Suda", 2024);

        // 2. Create shop "Campus Store" and add 3 products
        Shop shop = new Shop("Campus Store");
        Product notebook = new Product("P001", "Notebook", 59.5, 20, "Stationery");
        Product pen = new Product("P002", "Pen", 15.0, 50, "Stationery");
        Product bag = new Product("P003", "Bag", 250.0, 2, "Accessories");
        shop.addProduct(notebook);
        shop.addProduct(pen);
        shop.addProduct(bag);

        // 3. Print the book, P001, and the shop summary
        book.printInfo();
        notebook.printInfo();
        shop.printSummary();
    }
}
