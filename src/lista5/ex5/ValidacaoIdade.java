package lista5.ex5;

// Exercício 5: exceção propagada de um método para outro
public class ValidacaoIdade {
    /*
     * throw  -> é o comando que LANÇA a exceção, dentro do método.
     * throws -> fica na ASSINATURA e avisa que o método pode lançar a exceção,
     *           passando a responsabilidade de tratar para quem o chamou.
     */
    static void validarIdade(int idade) throws Exception {
        if (idade < 0) {
            throw new Exception("Idade não pode ser negativa: " + idade);
        }
        System.out.println("Idade válida: " + idade);
    }

    // Chama validarIdade() e trata a exceção
    static void testarIdade(int idade) {
        try {
            validarIdade(idade);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        testarIdade(20);
        testarIdade(0);
        testarIdade(-3);
    }
}
