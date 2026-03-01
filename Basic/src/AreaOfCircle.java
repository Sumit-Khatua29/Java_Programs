public class AreaOfCircle {
    public static void main(String[] args) {
        double rad = Double.parseDouble(args[0]);
        final double pi = 3.14;
        double area  = pi * rad * rad;
        System.out.println("Area of Circle = " + area);
    }
}
