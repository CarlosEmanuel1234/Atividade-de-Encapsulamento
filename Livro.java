class Livro {
    private String titulo;
    private String autor;
    private boolean disponivel;

    public Livro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = true;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void emprestar() {
        if (disponivel) {
            disponivel = false;
        }
    }

    public void devolver() {
        disponivel = true;
    }

    @Override
    public String toString() {
        return "Livro: " + titulo + ", Autor: " + autor + ", Status: " + (disponivel ? "Disponível" : "Emprestado");
    }
}

class Biblioteca {
    private Livro[] livros;
    private int contador;

    public Biblioteca(int capacidade) {
        livros = new Livro[capacidade];
        contador = 0;
    }

    public void adicionarLivro(Livro livro) {
        if (contador < livros.length) {
            livros[contador] = livro;
            contador++;
        } else {
            System.out.println("Biblioteca cheia! Não é possível adicionar o livro: " + livro.getTitulo());
        }
    }

    public void emprestarLivro(String titulo) {
        for (int i = 0; i < contador; i++) {
            if (livros[i].getTitulo().equalsIgnoreCase(titulo)) {
                if (livros[i].isDisponivel()) {
                    livros[i].emprestar();
                    System.out.println("Livro '" + titulo + "' emprestado com sucesso!");
                } else {
                    System.out.println("Livro '" + titulo + "' já está emprestado!");
                }
                return;
            }
        }
        System.out.println("Livro '" + titulo + "' não encontrado!");
    }

    public void devolverLivro(String titulo) {
        for (int i = 0; i < contador; i++) {
            if (livros[i].getTitulo().equalsIgnoreCase(titulo)) {
                if (!livros[i].isDisponivel()) {
                    livros[i].devolver();
                    System.out.println("Livro '" + titulo + "' devolvido com sucesso!");
                } else {
                    System.out.println("Livro '" + titulo + "' já está disponível!");
                }
                return;
            }
        }
        System.out.println("Livro '" + titulo + "' não encontrado!");
    }

    public void mostrarLivros() {
        if (contador == 0) {
            System.out.println("Nenhum livro cadastrado na biblioteca.");
        } else {
            System.out.println("Livros na biblioteca:");
            for (int i = 0; i < contador; i++) {
                System.out.println(livros[i]);
            }
        }
    }

    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca(5);

        biblioteca.adicionarLivro(new Livro("O Senhor dos Anéis", "J.R.R. Tolkien"));
        biblioteca.adicionarLivro(new Livro("1984", "George Orwell"));
        biblioteca.adicionarLivro(new Livro("Dom Quixote", "Miguel de Cervantes"));

        System.out.println("Estado inicial dos livros:");
        biblioteca.mostrarLivros();

        System.out.println("\nRealizando empréstimo de '1984':");
        biblioteca.emprestarLivro("1984");

        System.out.println("\nEstado após empréstimo:");
        biblioteca.mostrarLivros();

        System.out.println("\nRealizando devolução de '1984':");
        biblioteca.devolverLivro("1984");

        System.out.println("\nEstado final dos livros:");
        biblioteca.mostrarLivros();
    }
}