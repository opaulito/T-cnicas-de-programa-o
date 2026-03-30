package servico;

import java.util.ArrayList;
import modelo.Animal;

public class Abrigo {
    private ArrayList<Animal> animais;

    public Abrigo() {
        animais = new ArrayList<>();
    }

    public void adicionarAnimal(Animal animal) {
        animais.add(animal);
    }

    public void listarAnimais() {
        for (Animal a : animais) {
            System.out.println(a);
        }
    }

    public void adotarAnimal(String nome) {
        for (Animal a : animais) {
            if (a.getNome().equalsIgnoreCase(nome) && !a.isAdotado()) {
                a.adotar();
                System.out.println(nome + " foi adotado");
                return;
            }
        }
        System.out.println("Animal não encontrado ou já adotado");
    }

    public void emitirSons() {
        for (Animal a : animais) {
            System.out.println(a.getNome() + ": " + a.emitirSom());
        }
    }

    public Animal buscarAnimal(String nome) {
        for (Animal a : animais) {
            if (a.getNome().equalsIgnoreCase(nome)) {
                return a;
            }
        }
        return null;
    }
}