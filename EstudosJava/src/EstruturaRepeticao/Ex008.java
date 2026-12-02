package EstruturaRepeticao;

import java.util.Scanner;

public class Ex008 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int num1 = input.nextInt();
        System.out.print("Digite outro número: ");
        int num2 = input.nextInt();

        for (int i = num1; i < num2 - 1; i++) {
            System.out.println(i + 1);

        }
    }
}
