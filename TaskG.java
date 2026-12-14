import java.util.Scanner;

public class TaskG {

    // Um número de Armstrong possui a seguinte característica: a soma dos
    // algarismos elevados à
    // quantidade de algarismos é igual ao próprio número.
    // Por exemplo:
    // 2 = 2^1 (1 algarismo => somar todos os algarismos elevados a 1)
    // 407 =4^3 + 0^3 + 7^3 (3 algarismos => somar todos os algarismos elevados a 3)
    // 1634 = 1^4 + 6^4 + 3^4 + 4^4 (4 algarismos => somar todos os algarismos
    // elevados a 4)
    // a) Construa um método para verificar se um número inteiro é um número de
    // Armstrong.
    // b) Faça um programa que imprima todos os números de Armstrong até um valor N
    // inserido pelo
    // utilizador.

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int input = scanner.nextInt();
        int accumulator = 0;
        double exp;
        double compare = 0;

        for (int i = 0; i <= input; i++) {

            exp = (double) String.valueOf(i).length();

            if (i < 10) {
                accumulator = (int) Math.pow(i, exp);
            } else {

                for (int j = i; j >= 1; j /= 10) {

                    // System.out.printf("%d \n", j);

                    compare = j % 10;

                    accumulator += (int) Math.pow(compare, exp);
                }
            }

            if (i == accumulator) {
                System.out.println(i);
            }
            accumulator = 0;
        }

    }
}
