public class mobile {
    String brandname;
    double screen_size;

    void display() {
        System.out.println("Brand: " + brandname);
        System.out.println("Screen Size: " + screen_size);
}
public static void main1(String[] args) {
    mobile m = new mobile();
    m.brandname = "Samsung";
    m.screen_size = 6.5;
    m.display();
}
public static void main2(String[] args) {
    mobile m = new mobile();
    m.brandname = "xiaomi";
    m.screen_size = 8;
    m.display();
}
public static void main3(String[] args) {
    mobile m = new mobile();
    m.brandname = "OnePlus";
    m.screen_size = 10;
    m.display();
}
public static void main4(String[] args) {
    mobile m = new mobile();
    m.brandname = "iPhone";
    m.screen_size = 12;
    m.display();
}
public static void main5(String[] args) {
    mobile m = new mobile();
    m.brandname = "Google";
    m.screen_size = 14;
    m.display();
}
public static void main(String[] args) {
    main1(args);
    main2(args);
    main3(args);
    main4(args);
    main5(args);
}
}