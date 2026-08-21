interface Drawable {
    void draw();
}

interface Printable {
    void print();
}

class Document implements Drawable, Printable {
    public void draw() {
        System.out.println("Drawing the document diagram...");
    }

    public void print() {
        System.out.println("Printing the document text...");
    }
}

public class MultipleInheritanceDemo {
    public static void main(String[] args) {
        Document doc = new Document();
        doc.draw();
        doc.print();
    }
}