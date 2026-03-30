package modelo;

public class Gato extends Animal {

    public Gato(String nome, int idade, String historicoSaude) {
        super(nome, idade, "Gato", historicoSaude);
    }

    public String emitirSom() {
        return "Miau";
    }
}