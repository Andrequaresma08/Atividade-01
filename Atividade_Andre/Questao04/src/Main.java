public class Main {
    public static void main(String[] args) throws Exception {
           ContaBancaria conta1 = new ContaBancaria();
        conta1.numeroConta = "001";
        conta1.titular = "Maria";
        conta1.saldo = 1000.0;

        ContaBancaria conta2 = new ContaBancaria();
        conta2.numeroConta = "002";
        conta2.titular = "João";
        conta2.saldo = 500.0;

        // 2. Operações na conta1
        System.out.println("=== Operações Conta 1 ===");
        conta1.consultarSaldo();
        conta1.depositar(200.0);
        conta1.sacar(150.0);
        conta1.consultarSaldo();

        // 2. Operações na conta2
        System.out.println("\n=== Operações Conta 2 ===");
        conta2.consultarSaldo();
        conta2.depositar(300.0);
        conta2.sacar(1000.0); // vai dar saldo insuficiente
        conta2.consultarSaldo();
    }
}
