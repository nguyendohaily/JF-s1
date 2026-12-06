import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap ban kinh: ");
        double r = scanner.nextDouble();

        double area = Math.PI * r * r;

        System.out.printf("Dien tich: %.2f\n", area);

        scanner.close();
    }
}