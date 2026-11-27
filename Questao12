// Questão 12 — Sequência de Pell
public class Questao12 {

    // p(0) = 0, p(1) = 1
    // p(n) = 2 * p(n-1) + p(n-2), se n > 1
    public static int pell(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        return 2 * pell(n - 1) + pell(n - 2);
    }

    public static void main(String[] args) {
        int n = 6;
        System.out.println("O " + n + "-esimo numero de Pell eh: " + pell(n)); // 70
    }
}
