package EstruturaRepeticao;
/*
Faça um programa que peça 10 números inteiros, calcule e mostre a quantidade
de números pares e a quantidade de números impares.
 */
import java.util.ArrayList;
import java.util.Scanner;

public class Ex010 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int cont = 0;

        ArrayList<Integer> lista = new ArrayList<>();
        ArrayList<Integer> par = new ArrayList<>();
        ArrayList<Integer> impar = new ArrayList<>();

        while (cont < 10) {
            System.out.printf("Digite o %dº numero: ", cont + 1);
            int num = sc.nextInt();

            lista.add(num);
            cont++;
        }

        for(int numero : lista) {
            ehPar(numero);
            if (ehPar(numero) == 1){
                par.add(numero);
            }
            else {
                impar.add(numero);
            }
        }

        System.out.println("Ao total foram digitados: " + par.size() + " números pares");
        System.out.print("Os números pares digitados foram: ");
        for (int numero : par) {
            System.out.print(numero + " ");
        }
        System.out.println();
        System.out.println("Ao total foram digitados: " + impar.size() + " números impares");
        System.out.print("Os números impares digitados foram: ");
        for (int numero : impar) {
            System.out.print(numero + " ");
        }
        sc.close();
    }
    public static int ehPar(int num) {
        if (num % 2 == 0) {
            return 1;
        }
        else {
            return 0;
        }
    }
}
