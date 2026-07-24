public class volume {

}

class area {
    double area;

    area(double r) {
        area = 3.14 * r * r;
        System.out.println("Area of the circle is: " + area);
    }

    area(int side) {
        area = side * side;
        System.out.println("Area of the square is: " + area);
    }

    area(int length, int breadth) {
        area = length * breadth;
        System.out.println("Area of the rectangle is: " + area);
    }

    area(area a) {
        area = a.area;
        System.out.println("copied area:" + area);
    }

    public static void main(String[] args) {
        area c = new area(5.0);
        area s = new area(4);
        area r = new area(6, 3);

        area copy = new area(r);
    }
}
