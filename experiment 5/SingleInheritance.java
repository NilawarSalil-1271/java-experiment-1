// Parent Class
class Book {
    String title = "Basic Java"; 
}

// Child Class inherits from Parent using 'extends'
class BookInfo extends Book {
    int price = 500;

    void show() {
        // It can use 'title' from the parent class!
        System.out.println("Title: " + title);
        System.out.println("Price: $" + price);
    }
}

public class SingleInheritance {
    public static void main(String[] args) {
        BookInfo myBook = new BookInfo();
        myBook.show(); 
    }
}