package avaliacaomentoriatech;

import java.util.Scanner;

public class sistemaescolar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite as 8 notas anuais do aluno:");
        double[] notas = new double[8];
        for (int i = 0; i < 8; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }

        double[] mediasBimestrais = new double[4];
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[i * 2] + notas[i * 2 + 1]) / 2;
            System.out.println("Média do bimestre " + (i + 1) + ": " + String.format("%.2f", mediasBimestrais[i]));
        }

        double mediaSemestral1 = (mediasBimestrais[0] + mediasBimestrais[1]) / 2;
        double mediaSemestral2 = (mediasBimestrais[2] + mediasBimestrais[3]) / 2;
        System.out.println("Média do semestre 1: " + String.format("%.2f", mediaSemestral1));
        System.out.println("Média do semestre 2: " + String.format("%.2f", mediaSemestral2));

        double mediaFinal = (mediaSemestral1 + mediaSemestral2) / 2;
        System.out.println("Média final: " + String.format("%.2f", mediaFinal));
    }
}
