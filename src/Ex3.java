import java.util.Scanner;

public class Ex3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int totalAlunos = 0, aprovados = 0, reprovados = 0, exame = 0;
        double somaMedias = 0;
        String nomeMaior = "", nomeMenor = "";
        double maiorMedia = Double.NEGATIVE_INFINITY;
        double menorMedia = Double.POSITIVE_INFINITY;
        String continuar;

        do {
            System.out.print("Nome do aluno: ");
            String nome = sc.nextLine().trim();
            while (nome.isEmpty()) {
                System.out.print("Nome vazio. Digite o nome do aluno: ");
                nome = sc.nextLine().trim();
            }

            double nota1 = lerNota(sc, "Nota 1 (0-10): ");
            double nota2 = lerNota(sc, "Nota 2 (0-10): ");

            double media = (nota1 + nota2) / 2.0;
            System.out.printf("%s obteve média: %.2f%n", nome, media);

            if (media < 4.0) {
                System.out.println("Situação: Reprovado");
                reprovados++;
            } else if (media < 6.0) {
                System.out.println("Situação: Exame");
                exame++;
            } else {
                System.out.println("Situação: Aprovado");
                aprovados++;
            }

            totalAlunos++;
            somaMedias += media;

            if (media > maiorMedia) {
                maiorMedia = media;
                nomeMaior = nome;
            }
            if (media < menorMedia) {
                menorMedia = media;
                nomeMenor = nome;
            }

            System.out.print("Deseja cadastrar outro aluno? (s/n): ");
            continuar = sc.nextLine().trim();

        } while (continuar.equalsIgnoreCase("s"));

        System.out.println("\n--- RESUMO DA TURMA ---");
        System.out.println("Total de alunos: " + totalAlunos);
        System.out.println("Aprovados: " + aprovados);
        System.out.println("Reprovados: " + reprovados);
        System.out.println("Exame: " + exame);
        double mediaTurma = totalAlunos > 0 ? somaMedias / totalAlunos : 0.0;
        System.out.printf("Média da classe: %.2f%n", mediaTurma);

        if (totalAlunos > 0) {
            System.out.printf("Maior média: %s com %.2f%n", nomeMaior, maiorMedia);
            System.out.printf("Menor média: %s com %.2f%n", nomeMenor, menorMedia);
        }

        sc.close();
    }

    private static double lerNota(Scanner sc, String prompt) {
        double nota;
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextDouble()) {
                nota = sc.nextDouble();
                sc.nextLine(); // consome newline
                if (nota >= 0.0 && nota <= 10.0) return nota;
                System.out.println("Nota inválida. Digite entre 0 e 10.");
            } else {
                sc.nextLine();
                System.out.println("Entrada inválida. Digite um número.");
            }
        }
    }
}

