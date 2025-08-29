public class Pessoa {
    // Atributos públicos
    public String nome;
    public int idade;

    // Construtor
    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    // Método main
    public static void main(String[] args) {
        // Criando dois objetos Pessoa
        Pessoa pessoa1 = new Pessoa("Carlos", 20);
        Pessoa pessoa2 = new Pessoa("Maria", 25);

        // Imprimindo os valores
        System.out.println("Pessoa 1: Nome = " + pessoa1.nome + ", Idade = " + pessoa1.idade);
        System.out.println("Pessoa 2: Nome = " + pessoa2.nome + ", Idade = " + pessoa2.idade);
    }
}
