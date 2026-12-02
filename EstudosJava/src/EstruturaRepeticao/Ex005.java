package EstruturaRepeticao;

import java.util.Scanner;
/*
Faça um programa que leia 5 números e informe a soma e a média dos números.
 */
public class Ex005 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;
        int soma = 0;
        for (int i = 0; i < 5; i++) {

            System.out.println("Digite um numero: ");
            num = sc.nextInt();
            soma += num;
        }
        double media = soma / 5;
        System.out.println("A soma dos números foi: " + soma);
        System.out.println("A media dos números foi: " + media);
        sc.close();
    }
}
