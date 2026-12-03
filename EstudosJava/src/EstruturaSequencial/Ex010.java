package EstruturaSequencial;

import java.util.Locale;
import java.util.Scanner;

/*
Tendo como dados de entrada um arquivo em Gigabytes,
construa um algoritmo que faça a conversão para Megabytes, usando a seguinte fórmula:
Gigabytes * 1024
 */
public class Ex010 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite quantos Gigabytes tem o arquivo: ");
        double gigabytes = sc.nextDouble();

        double megabytes = gigabytes * 1024;

        System.out.printf("%.1f GB convertidos para Megabytes é: %.2f", gigabytes, megabytes);

        sc.close();
    }
}
