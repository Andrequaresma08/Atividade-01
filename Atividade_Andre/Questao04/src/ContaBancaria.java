public class ContaBancaria {
   
    String numeroConta;
    String titular;
    double saldo;

    void depositar(double valor) {
        saldo += valor;
        System.out.println("Depósito de R$ " + valor + " realizado com sucesso.");
    }


    void sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque de R$ " + valor + " realizado com sucesso.");
        } else {
            System.out.println("Saldo insuficiente para saque de R$ " + valor);
        }
    }

   
    void consultarSaldo() {
        System.out.println("Saldo atual da conta " + numeroConta + ": R$ " + saldo);
    }
}
