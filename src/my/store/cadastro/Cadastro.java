package my.store.cadastro;

public class Cadastro {
     private String nome;
     private int id;


    public Cadastro(String nome, int saldo, int id) {
        this.nome = nome;
        this.saldo = saldo;
        this.id = id;
    }

    public void exibirDados() {
        System.out.println("Nome: " + this.nome);
        System.out.println("ID: " + this.id);
    }
}
