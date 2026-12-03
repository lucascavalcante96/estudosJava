package EstruturaSequencial;

import java.util.Locale;
import java.util.Scanner;

/*
João, um pescador, comprou um microcomputador para controlar o rendimento
diário de seu trabalho. Toda vez que ele traz um peso de peixes maior que o
estabelecido pelo regulamento de pesca do estado de São Paulo (50 quilos)
deve pagar uma multa de R$ 4,00 por quilo excedente. João precisa que você
faça um programa que leia a variável peso (peso de peixes) e calcule o excesso.
Gravar na variável excesso a quantidade de quilos além do limite e na variável
multa o valor da multa que João deverá pagar. Imprima os dados do programa com
as mensagens adequadas.
 */

public class Ex012 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite abaixo quantos Kilos de peixe.");
        double kg = sc.nextDouble();

        double excesso = kg - 50;

        double multa = excesso * 4;

        System.out.printf("Você pescou %.1f Kilos de peixe.\n", kg);
        System.out.printf("O total excesso foi de: %.2f\n", excesso);
        System.out.printf("O total multa foi de: %.2f\n", multa);

        sc.close();
    }
}
