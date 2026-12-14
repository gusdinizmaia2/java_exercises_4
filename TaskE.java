// E - ALGARISMOS EM POSIÇÕES COMUNS
// a) Implemente um módulo que dados dois números inteiros positivos retorne a quantidade de dígitos
// comuns nas mesmas posições.
// b) Elabore um programa que leia N pares de valores inteiros positivos, sendo N introduzido pelo
// utilizador e validado. Após a leitura dos N pares de valores o programa deve apresentar o par que tiver
// mais dígitos comuns nas mesmas posições. No caso de haver mais do que um par com a mesma
// quantidade de dígitos em comum, deve ser apresentado o último par encontrado.
// O resultado deve conter apenas o par em causa no formato "numero1/numero2".
// No caso de não haver nenhum par de números que tenha algarismos em comum deve ser apresentada
// a mensagem: "no results".

import java.util.Scanner;

public class TaskE {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int inputs = scanner.nextInt();

        int numberA;
        int numberB;
        int compare;
        int pointsOfCouple = 0;
        int greatestScored = 0;

        // String[] couples = new String[inputs];
        // int[] numberOfCoincidences = new int[inputs];

        StringBuilder couple = new StringBuilder();

        for (int i = 0; i < inputs; i++) {

            numberA = scanner.nextInt();
            numberB = scanner.nextInt();

            for (int a = numberA, b = numberB; a >= 1; a /= 10, b /= 10) {

                compare = a % 10;

                if (a % 10 == b % 10) {

                    pointsOfCouple++;

                }

            }

            if (pointsOfCouple >= greatestScored) {
                greatestScored = pointsOfCouple;
                couple.replace(0, couple.length(), String.valueOf(numberA) + "/" + String.valueOf(numberB));
            }

            // couples[i] = String.valueOf(numberA) + "/" + String.valueOf(numberB);

            pointsOfCouple = 0;

        }

        couple.toString();

        if (greatestScored == 0) {
            System.out.println("no results");
        } else {
            System.out.println(couple);
        }

    }

}
