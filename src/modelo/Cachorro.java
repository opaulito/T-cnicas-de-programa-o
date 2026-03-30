package modelo;

public class Cachorro extends Animal {

    public Cachorro(String nome, int idade, String historicoSaude) {
        super(nome, idade, "Cachorro", historicoSaude);
    }

    public String emitirSom() {
        return "Latido";
    }
}