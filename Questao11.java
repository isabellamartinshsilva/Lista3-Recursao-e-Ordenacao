// Questão 11 — Sequência de Tribonacci
public class Questao11 {

    // f(0) = 0, f(1) = 0, f(2) = 1
    // f(n) = f(n-1) + f(n-2) + f(n-3), se n > 2
    public static int tribonacci(int n) {
        if (n == 0 || n == 1) {
            return 0;
        }
        if (n == 2) {
            return 1;
        }
        return tribonacci(n - 1) + tribonacci(n - 2) + tribonacci(n - 3);
    }

    public static void main(String[] args) {
        int n = 7;
        int resultado = tribonacci(n);
        System.out.println("O " + n + "-esimo numero de Tribonacci eh: " + resultado); // 13
    }
}
