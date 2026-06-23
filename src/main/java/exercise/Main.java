package exercise;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập tử số 1: ");
        int numerator1 = sc.nextInt();
        System.out.println("Nhập mẫu số 1: ");
        int denominator1 = sc.nextInt();
        System.out.println("Nhập tử số 2: ");
        int numerator2 = sc.nextInt();
        System.out.println("Nhập mẫu số 2: ");
        int denominator2 = sc.nextInt();
        int totalNumerator = numerator1 * denominator2 + denominator1 * numerator2;
        int totalDenominator = denominator1 * denominator2;
        System.out.printf("Tổng của hai phân số là: %d/%d", totalNumerator, totalDenominator);
    }
}