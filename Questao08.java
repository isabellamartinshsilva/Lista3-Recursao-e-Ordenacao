// Questão 08 — Soma dos primeiros N inteiros: 1 + 2 + ... + N
public class Questao08 {

    // soma(n) = n + soma(n - 1), com soma(1) = 1
    public static int soma(int n) {
        if (n == 1) {
            return 1;
        }
        return n + soma(n - 1);
    }

    public static void main(String[] args) {
        int n = 4;
        System.out.println("Soma de 1 ate " + n + ": " + soma(n)); // 10
    }
}
