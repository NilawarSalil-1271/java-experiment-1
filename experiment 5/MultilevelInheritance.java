// Grandparent
class Book {
    String title = "Learn java";
}

// Parent
class BookInfo extends Book {
    int price = 300;
}

// Child inherits from Parent (and gets Grandparent's features too)
class BookSales extends BookInfo {
    int copiesSold = 50;

    void showAll() {
        System.out.println("Title: " + title);       // From Grandparent
        System.out.println("Price: $" + price);      // From Parent
        System.out.println("Copies Sold: " + copiesSold); // From Child
    }
}

public class MultilevelInheritance {
    public static void main(String[] args) {
        BookSales sales = new BookSales();
        sales.showAll();
    }
}