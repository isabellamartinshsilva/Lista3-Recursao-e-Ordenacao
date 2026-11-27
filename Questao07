// Questão 07 — Verificar se um número é primo (recursivo)
public class Questao07 {

    // Testa os divisores a partir de "divisor" (a chamada inicial usa divisor = 2).
    public static boolean ehPrimo(int n, int divisor) {
        if (n < 2) {
            return false;                 // 0 e 1 não são primos
        }
        if (divisor * divisor > n) {
            return true;                  // nenhum divisor encontrado até a raiz de n
        }
        if (n % divisor == 0) {
            return false;                 // encontrou um divisor
        }
        return ehPrimo(n, divisor + 1);   // testa o próximo divisor
    }

    public static void main(String[] args) {
        int[] testes = {1, 2, 7, 9, 13, 20};
        for (int i = 0; i < testes.length; i++) {
            System.out.println(testes[i] + " eh primo? " + ehPrimo(testes[i], 2));
        }
    }
}
