import java.util.Locale;
import java.util.Scanner;

// Questão 02 — Preços de livros — Selection Sort
public class Questao02 {

    // Ordena o vetor em ordem crescente usando Selection Sort
    public static void selectionSort(double[] v) {
        for (int i = 0; i < v.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < v.length; j++) {
                if (v[j] < v[min]) {
                    min = j;
                }
            }
            if (min != i) {
                double aux = v[i];
                v[i] = v[min];
                v[min] = aux;
            }
        }
    }

    public static void main(String[] args) {
        // Locale.US para ler e mostrar os preços com ponto (ex.: 19.99)
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        int s = sc.nextInt();

        for (int secao = 1; secao <= s; secao++) {
            int n = sc.nextInt();
            double[] precos = new double[n];
            for (int i = 0; i < n; i++) {
                precos[i] = sc.nextDouble();
            }

            selectionSort(precos);

            System.out.print("Precos ordenados da secao " + secao + ":");
            for (int i = 0; i < n; i++) {
                System.out.print(String.format(Locale.US, " %.2f", precos[i]));
            }
            System.out.println();
            System.out.println(String.format(Locale.US, "Preco mais barato da secao %d: %.2f", secao, precos[0]));
            System.out.println(String.format(Locale.US, "Preco mais caro da secao %d: %.2f", secao, precos[n - 1]));
        }

        sc.close();
    }
}
