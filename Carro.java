public class Carro {
    // Atributos privados
    private String marca;
    private int ano;

    // Construtor
    public Carro(String marca, int ano) {
        this.marca = marca;
        this.ano = ano;
    }

    // Getters
    public String getMarca() {
        return marca;
    }

    public int getAno() {
        return ano;
    }

    // Método main
    public static void main(String[] args) {
        // Criando um objeto Carro
        Carro carro1 = new Carro("Toyota", 2022);

        // Exibindo informações usando getters
        System.out.println("Carro:");
        System.out.println("Marca = " + carro1.getMarca());
        System.out.println("Ano   = " + carro1.getAno());
    }
}
