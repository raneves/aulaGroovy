package cliente;

public class Produto {
    private String nome;
    private double valor;

    public Produto(String nome, double valor) {
        this.nome = nome;
    }

    public String getNome() {
        System.out.println("Chamando o getNome");
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getValor() {
        System.out.println("Chamando o getValor");
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
}
