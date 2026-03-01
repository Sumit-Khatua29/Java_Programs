public class VolumeOfSphere {
    public static void main(String[] args) {
        double rad = Double.parseDouble(args[0]);
        final double pi = 3.14;
        double vol = 4.0/3 * pi * rad * rad * rad;
        System.out.println("Volume of Sphere = " + vol);
    }
}
