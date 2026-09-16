package lista3.ex4;

// Exercício 4: polimorfismo com sobrescrita
public class TestaAnimal {
    public static void main(String[] args) {
        Animal[] animais = { new Cachorro(), new Gato() };
        for (Animal animal : animais) {
            animal.emitirSom(); // executa a versão da classe real do objeto
        }
    }
}
