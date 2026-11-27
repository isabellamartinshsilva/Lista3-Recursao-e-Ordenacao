// Questão 09 — Soma dos inversos: 1 + 1/2 + 1/3 + ... + 1/N
public class Questao09 {

    // somaInversos(n) = 1/n + somaInversos(n - 1), com somaInversos(1) = 1
    public static double somaInversos(int n) {
        if (n == 1) {
            return 1.0;
        }
        return 1.0 / n + somaInversos(n - 1);
    }

    public static void main(String[] args) {
        int n = 4;
        System.out.println("Soma dos inversos de 1 ate " + n + ": " + somaInversos(n)); // 2.0833...
    }
}
