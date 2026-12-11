import java.util.Scanner;

public class TaskA {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        int limit = scanner.nextInt();

        int acumulator = 0;

        int numberOfDigits = 0;

        int newValue;

        double media;

        int i;


        for(i = 0; ; i++){

            newValue = scanner.nextInt();

            numberOfDigits = Integer.toString(newValue).length();

            System.out.println(limit + " " + numberOfDigits);
            if(numberOfDigits>=limit){
                break;
            }
            
            acumulator += newValue;

        }


        media =  (double)acumulator/(double)i;

        System.out.printf("%.2f%n",media);
        // System.out.println(media);

        // return media;

    }

    static int numberOfDigits(int number){

        String digits = Integer.toString(number);

        return digits.length();

    }

    

}
