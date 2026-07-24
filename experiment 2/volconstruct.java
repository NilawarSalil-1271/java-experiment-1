public class volconstruct{
    double length, breadth, height;
    public volconstruct(double l, double b, double h){
        length = l;
        breadth = b;
        height = h;
    }
    public double volume(){
        return length * breadth * height;
    }
    public static void main(String[] args) {
        volconstruct v = new volconstruct(10, 20, 30);
        System.out.println("Volume of the box is: " + v.volume());
    }
}