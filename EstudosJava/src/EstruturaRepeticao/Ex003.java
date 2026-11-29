package EstruturaRepeticao;

import java.util.Scanner;

public class Ex003 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nome;
        int idade;
        double salario;
        char estadoCivil;

        while (true) {
            {
            }
            System.out.print("Digite seu nome: ");
            nome = sc.nextLine();
            if (nome.length() < 3) {
                System.out.println("Nome Invalido!");
            } else {
                break;
            }
        }
        while (true) {
            System.out.print("Digite sua idade: ");
            idade = sc.nextInt();
            if (idade < 0 || idade > 150) {
                System.out.println("Idade Invalida!");
            } else {
                break;
            }
        }
        while (true) {
            System.out.print("Digite seu salario: ");
            salario = sc.nextDouble();
            if (salario < 0) {
                System.out.println("Salario Invalido!");
            } else {
                break;
            }
        }
        while (true) {
            System.out.println("Digite seu Estado Civil S - C - V - D");
            estadoCivil = sc.next().charAt(0);
            estadoCivil = Character.toUpperCase(estadoCivil);
            System.out.println(estadoCivil);
            if (estadoCivil == 'S' || estadoCivil == 'C' || estadoCivil == 'V' || estadoCivil == 'D') {
                break;

            } else {
                System.out.println("Estado Civil Invalido!");
            }
        }

        System.out.printf("Nome: %s\n", nome);
        System.out.printf("Idade: %d\n", idade);
        System.out.printf("Salario: %.2f\n", salario);
        System.out.printf("Estado Civil: %c\n", estadoCivil);


        sc.close();
    }
}
