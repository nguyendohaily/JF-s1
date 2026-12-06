import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap tu so phan so 1 (a): ");
        int a = scanner.nextInt();
        System.out.print("Nhap mau so phan so 1 (b): ");
        int b = scanner.nextInt();

        System.out.print("Nhap tu so phan so 2 (c): ");
        int c = scanner.nextInt();
        System.out.print("Nhap mau so phan so 2 (d): ");
        int d = scanner.nextInt();

        int tuSo = a * d + b * c;
        int mauSo = b * d;

        System.out.println("ket qua : " + tuSo + "/" + mauSo);

        scanner.close();
    }
}