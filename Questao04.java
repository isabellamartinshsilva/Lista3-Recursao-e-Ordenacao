// Questão 04 — Fatorial (recursivo)
public class Questao04 {

    // fatorial(n) = n * fatorial(n - 1), com fatorial(0) = 1
    public static long fatorial(int n) {
        if (n == 0) {
            return 1;
        }
        return n * fatorial(n - 1);
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.println("Fatorial de " + n + ": " + fatorial(n)); // 120
    }
}
