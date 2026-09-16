package lista3.ex5;

// Exercício 5: sobrecarga do método somar()
public class Calculadora {
    int somar(int a, int b) {
        return a + b;
    }

    double somar(double a, double b) {
        return a + b;
    }

    int somar(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        Calculadora calc = new Calculadora();
        System.out.println("Dois inteiros: " + calc.somar(2, 3));
        System.out.println("Dois doubles: " + calc.somar(2.5, 3.2));
        System.out.println("Três inteiros: " + calc.somar(1, 2, 3));
    }
}
