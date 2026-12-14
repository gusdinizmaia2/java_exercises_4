import java.util.Scanner;

public class TaskB {

    // Faça um programa que represente sob a forma de gráficos de barras, o número
    // de positivas e
    // negativas dos alunos de uma turma a um conjunto de disciplinas.
    // O programa deverá começar por ler o nº de alunos da turma e o nº de
    // disciplinas e, para cada
    // disciplina, ler o nome da disciplina e o nº de alunos aprovados.
    // Deve implementar um módulo para imprimir a informação acerca de uma
    // disciplina.
    // O output produzido deverá ter o seguinte aspeto, em que cada aluno será
    // representado por um
    // asterisco (*)
    public static void main(String[] args) {

        int approved = 0;
        int failed = 0;

        Scanner scanner = new Scanner(System.in);

        int students = scanner.nextInt();
        int subjects = scanner.nextInt();
        scanner.nextLine();

        StringBuilder str = new StringBuilder();

        for (int i = 0; i < subjects; i++) {

            str.append(scanner.nextLine());

            approved = scanner.nextInt();
            scanner.nextLine();

            failed = students - approved;

            str.toString();
            System.out.println("Subject: " + str);
            System.out.println("- Approved: " + "*".repeat(approved));
            System.out.println("- Failed: " + "*".repeat(failed));

            str.delete(0, str.length());
        }

        // failed = input(aprovados) - numero total de estudantes

    }
}
