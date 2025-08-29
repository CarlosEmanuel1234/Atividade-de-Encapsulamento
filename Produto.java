public class Produto {
    // Atributos privados
    private String nome;
    private double preco;

    // Construtor
    public Produto(String nome, double preco) {
        this.nome = nome;
        setPreco(preco); // usa o setter para validar já na criação
    }

    // Getter e Setter para nome
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    // Getter e Setter para preço (com validação)
    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco >= 0) {
            this.preco = preco;
        } else {
            System.out.println("Erro: O preço não pode ser negativo!");
        }
    }

    // Método main para testar
    public static void main(String[] args) {
        // Criando produto válido
        Produto p1 = new Produto("Notebook", 3000.00);
        System.out.println("Produto: " + p1.getNome() + " - Preço: R$" + p1.getPreco());

        // Tentando criar produto com preço inválido
        Produto p2 = new Produto("Celular", -1500.00);
        System.out.println("Produto: " + p2.getNome() + " - Preço: R$" + p2.getPreco());

        // Alterando preço para valor válido
        p2.setPreco(1200.00);
        System.out.println("Preço atualizado: R$" + p2.getPreco());

        // Tentando alterar para valor inválido
        p2.setPreco(-500.00);
        System.out.println("Preço final: R$" + p2.getPreco());
    }
}
