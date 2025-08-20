import java.util.Scanner;

public class ProvaQuestao1 {




    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Recebendo as 8 notas uma a uma, sem usar for
        System.out.print("1º nota ");
        double nota1 = scanner.nextDouble();

        System.out.print("2º nota: ");
        double nota2 = scanner.nextDouble();

        System.out.print("3º nota: ");
        double nota3 = scanner.nextDouble();

        System.out.print("4º nota: ");
        double nota4 = scanner.nextDouble();

        System.out.print("5º nota: ");
        double nota5 = scanner.nextDouble();

        System.out.print("6º nota: ");
        double nota6 = scanner.nextDouble();

        System.out.print("7º nota: ");
        double nota7 = scanner.nextDouble();

        System.out.print("8º nota: ");
        double nota8 = scanner.nextDouble();

        // Cálculo das médias semestrais
        double mediaPrimeiroSemestre = (nota1 + nota2 + nota3 + nota4) / 4;
        double mediaSegundoSemestre = (nota5 + nota6 + nota7 + nota8) / 4;

        // Média final
        double mediaFinal = (mediaPrimeiroSemestre + mediaSegundoSemestre) / 2;

        // Mostrar resultados
        System.out.println("\nPráticas\n");

        System.out.printf("1º Bimestre: %.1f\n", nota1);
        System.out.printf("2º Bimestre: %.1f\n", nota2);
        System.out.printf("3º Bimestre: %.1f\n", nota3);
        System.out.printf("4º Bimestre: %.1f\n", nota4);
        System.out.printf("1º Semestre: %.1f\n", mediaPrimeiroSemestre);
        System.out.println("----------------------");

        System.out.printf("5º Bimestre: %.1f\n", nota5);
        System.out.printf("6º Bimestre: %.1f\n", nota6);
        System.out.printf("7º Bimestre: %.1f\n", nota7);
        System.out.printf("8º Bimestre: %.1f\n", nota8);
        System.out.printf("2º Semestre: %.1f\n", mediaSegundoSemestre);
        System.out.println("-----------------------");

        System.out.printf("\nMédia Final: %.1f\n", mediaFinal);

        scanner.close();
    }
}
    











