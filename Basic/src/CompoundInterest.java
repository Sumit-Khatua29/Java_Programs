public class CompoundInterest {
    public static void main(String[] args) {
        int p = Integer.parseInt(args[0]);
        int t = Integer.parseInt(args[1]);
        double r = Double.parseDouble(args[2]);
        int n = Integer.parseInt(args[3]);
        double a = p * Math.pow((1 + (r/100 * n)), n * t);
        double ci = a - p;
        System.out.println("Amount = " + a);
        System.out.println("Compound Interest = " + ci);
    }
}
