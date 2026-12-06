import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap chieu rong (width): ");
        float width = scanner.nextFloat();

        System.out.print("Nhap chieu cao (height): ");
        float height = scanner.nextFloat();

        float area = width * height;
        float circumference = 2 * (width + height);

        System.out.printf("Dien tich : %.2f\n", area);
        System.out.printf("Chu vi : %.2f\n", circumference);

        scanner.close();
    }
}