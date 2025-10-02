import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        double[] notas = new double[8];
        
        // Entrada das 8 notas
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota do " + (i + 1) + "º bimestre: ");
            notas[i] = sc.nextDouble();
        }
        
        // Cálculo das médias bimestrais (já são as notas recebidas)
        // Cálculo das médias semestrais
        double media1Semestre = (notas[0] + notas[1] + notas[2] + notas[3]) / 4;
        double media2Semestre = (notas[4] + notas[5] + notas[6] + notas[7]) / 4;
        
        // Cálculo da média final
        double mediaFinal = (media1Semestre + media2Semestre) / 2;
        
        // Apresentação dos resultados
        System.out.println("\nPráticas\n");
        System.out.printf("1º Bimestre: %.1f\n", notas[0]);
        System.out.printf("2º Bimestre: %.1f\n", notas[1]);
        System.out.printf("3º Bimestre: %.1f\n", notas[2]);
        System.out.printf("4º Bimestre: %.1f\n", notas[3]);
        System.out.printf("1º Semestre: %.1f\n", media1Semestre);
        System.out.println("----------------------");
        System.out.printf("5º Bimestre: %.1f\n", notas[4]);
        System.out.printf("6º Bimestre: %.1f\n", notas[5]);
        System.out.printf("7º Bimestre: %.1f\n", notas[6]);
        System.out.printf("8º Bimestre: %.1f\n", notas[7]);
        System.out.printf("2º Semestre: %.1f\n", media2Semestre);
        System.out.println("-----------------------");
        System.out.printf("Média Final: %.1f\n", mediaFinal);
        
        sc.close();
    }
}
