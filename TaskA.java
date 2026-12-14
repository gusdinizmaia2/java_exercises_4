import java.util.Scanner;

public class TaskA {

    // a) Construa um módulo para determinar a quantidade de dígitos de um número
    // dado como parâmetro.

    // b) Utilizando o módulo anterior faça um programa que leia uma sequência de
    // números inteiros com
    // menos de N algarismos e determine a sua média. O valor de N deve ser o
    // primeiro número a ser lido. A
    // sequência termina quando for introduzido um número com N ou mais algarismos.
    // A média deve ser visualizada com 2 casas decimais.

    // c) Adapte o programa para terminar no máximo ao fim de K números introduzidos

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int limit = scanner.nextInt();

        int accumulator = 0;

        int numberOfDigits = 0;

        int newValue;

        double media;

        int i;

        for (i = 0;; i++) {

            newValue = scanner.nextInt();

            numberOfDigits = Integer.toString(newValue).length();

            System.out.println(limit + " " + numberOfDigits);
            if (numberOfDigits >= limit) {
                break;
            }

            accumulator += newValue;

        }

        media = (double) accumulator / (double) i;

        System.out.printf("%.2f%n", media);
        // System.out.println(media);

        // return media;

    }

    static int numberOfDigits(int number) {

        String digits = Integer.toString(number);

        return digits.length();

    }

}
