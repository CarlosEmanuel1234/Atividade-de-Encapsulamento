class ContaBancaria {
    private int numeroConta;
    private double saldo;

    // Construtor
    public ContaBancaria(int numeroConta, double saldoInicial) {
        if (numeroConta <= 0) {
            throw new IllegalArgumentException("Número da conta deve ser positivo.");
        }
        this.numeroConta = numeroConta;
        this.saldo = saldoInicial;
    }

    // Método para depositar
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito de R$" + valor + " realizado com sucesso!");
        } else {
            System.out.println("X: Valor de depósito inválido.");
        }
    }

    // Método para sacar
    public void sacar(double valor) {
        if (valor <= saldo && valor > 0) {
            saldo -= valor;
            System.out.println("Saque de R$" + valor + " realizado com sucesso!");
        } else {
            System.out.println("X: Saldo insuficiente ou valor inválido.");
        }
    }

    // Getters
    public int getNumeroConta() {
        return numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }
}