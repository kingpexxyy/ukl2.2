package ukl;
import java.util.Scanner;

public class voltabung {
    public static double hitungVolume(double jariJari, double tinggi) {
        double volume = Math.PI * jariJari * jariJari * tinggi;
        return volume;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("masukkan jari-jari tabung (cm): ");
        double r = input.nextDouble();
        System.out.print("masukkan tinggi tabung (cm): ");
        double t = input.nextDouble();
        double volume = hitungVolume(r, t);
        System.out.println("volume tabung adalah: " + volume + " cm³");
        input.close();
    }
}
