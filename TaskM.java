import java.util.Scanner;

public class TaskM {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int number;
        int compare = 0;

        double negatives = 0;
        double positives = 0;
        double uniqueDigits = 0;

        int counterRepeatedDigits = 0;

        StringBuilder str = new StringBuilder();

        do {
            number = scanner.nextInt();
            if (number == 0) {
                break;
            }

            int absNumber = Math.abs(number);

            for (int i = absNumber; i > 0; i /= 10) {
                compare = i % 10;

                for (int j = i / 10; j > 0; j /= 10) {
                    if (j % 10 == compare) {
                        counterRepeatedDigits++;
                    }
                }
            }

            if (counterRepeatedDigits == 0) {
                uniqueDigits++;
                str.append(number).append("\n"); // Guarda na tua StringBuilder
            }

            if (number < 0) {
                negatives++;
            }
            if (number > 0) { // Como o 0 dá break acima, aqui basta > 0
                positives++;
            }

            counterRepeatedDigits = 0;

        } while (number != 0);

        double total = negatives + positives;

        System.out.print(str.toString());

        if (total > 0) {
            negatives = (negatives / total) * 100;
            positives = (positives / total) * 100;
            uniqueDigits = (uniqueDigits / total) * 100;

            System.out.printf("negatives: %.2f%%%n", negatives);
            System.out.printf("positives: %.2f%%%n", positives);
            System.out.printf("with unique digits: %.2f%%%n", uniqueDigits);
        }

        scanner.close();
    }
}
