public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        double cel = Double.parseDouble(args[0]);

        double fah = (cel * (9.0/5.0)) + 32;

        System.out.println("Temperature in Fahrenheit = " + fah);
    }
}
