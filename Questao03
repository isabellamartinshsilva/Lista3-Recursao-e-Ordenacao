import java.util.Scanner;

// Questão 03 — Avaliações de filmes — Bubble Sort (ordem decrescente)
public class Questao03 {

    // Ordena o vetor em ordem DECRESCENTE usando Bubble Sort
    public static void bubbleSort(int[] v) {
        for (int i = 0; i < v.length - 1; i++) {
            for (int j = 0; j < v.length - 1 - i; j++) {
                if (v[j] < v[j + 1]) {   // "<" para ordem decrescente
                    int aux = v[j];
                    v[j] = v[j + 1];
                    v[j + 1] = aux;
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] avaliacoes = new int[n];
        for (int i = 0; i < n; i++) {
            avaliacoes[i] = sc.nextInt();
        }

        bubbleSort(avaliacoes);

        System.out.print("Avaliacoes ordenadas:");
        for (int i = 0; i < n; i++) {
            System.out.print(" " + avaliacoes[i]);
        }
        System.out.println();
        System.out.println("Melhor avaliacao: " + avaliacoes[0]);
        System.out.println("Pior avaliacao: " + avaliacoes[n - 1]);

        sc.close();
    }
}
