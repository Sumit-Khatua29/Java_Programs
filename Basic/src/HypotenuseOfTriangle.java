public class HypotenuseOfTriangle {
    public static void main(String[] args) {
        double per = Double.parseDouble(args[0]);
        double base  = Double.parseDouble(args[1]);
        double hyp = Math.sqrt(per * per + base * base);
        System.out.println("Hypotenuse of Triangle = " + hyp);
    }
}
