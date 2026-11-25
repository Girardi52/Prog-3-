package lista5.ex3;

// Exercício 3: lançar exceção para número negativo
public class RaizQuadrada {
    static double calcularRaiz(int numero) throws IllegalArgumentException {
        if (numero < 0) {
            throw new IllegalArgumentException("Não existe raiz real de número negativo: " + numero);
        }
        return Math.sqrt(numero);
    }

    public static void main(String[] args) {
        int[] testes = { 0, 25, -4 };
        for (int numero : testes) {
            try {
                System.out.println("Raiz de " + numero + " = " + calcularRaiz(numero));
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }
}
