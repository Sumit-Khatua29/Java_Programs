public class SumOfNaturals {
    public static void main(String[] args) {
        int n = Integer.parseInt(args[0]);
        int sum = 0;
        for(int i = 0; i <= n ; i++){
            sum = sum + i;
        }
        System.out.println("Sum of " + n + " natural numbers are = " + sum);
    }
}
