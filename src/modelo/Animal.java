package modelo;

public class Animal {
    private String nome;
    private int idade;
    private String especie;
    private String historicoSaude;
    private boolean adotado;

    public Animal(String nome, int idade, String especie, String historicoSaude) {
        this.nome = nome;
        this.idade = idade;
        this.especie = especie;
        this.historicoSaude = historicoSaude;
        this.adotado = false;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public String getEspecie() {
        return especie;
    }

    public String getHistoricoSaude() {
        return historicoSaude;
    }

    public boolean isAdotado() {
        return adotado;
    }

    public void adotar() {
        this.adotado = true;
    }

    public String emitirSom() {
        return "Som";
    }

    public String toString() {
        return "Nome: " + nome + ", Idade: " + idade + ", Espécie: " + especie + ", Adotado: " + adotado;
    }
}