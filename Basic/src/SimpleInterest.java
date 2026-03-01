public class SimpleInterest {
    public static void main(String[] args) {
        int p = Integer.parseInt(args[0]);
        int t = Integer.parseInt(args[1]);
        double r = Double.parseDouble(args[2]);
        double si = (p * t * r)/100.0;
        System.out.println("Simple Interest = " + si);
    }
}
