package EstruturaRepeticao;
/*
Faça um programa que calcule o fatorial de um número inteiro fornecido pelo usuário. Ex.: 5!=5.4.3.2.1=120
 */

import java.util.Scanner;

public class Ex011 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.printf("Digite um número: ");
        int num = sc.nextInt();
        int fatorial = num;
        for (int i = num-1; i > 0; i--) {
            fatorial *=  i;

        }

        System.out.printf("%d!=", num);
        for (int i = num; i > 0; i--) {
            if (i == 1) {
                System.out.printf("%d",i);
            }
            else {
                System.out.printf("%d.", i);
            }


        }
        System.out.printf("=%d", fatorial);
        sc.close();
    }
}
