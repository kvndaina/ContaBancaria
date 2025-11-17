public class Main {
    public static void main(String[] args) {


        ContaBancaria conta1 = new ContaBancaria("Eren", 12345);
        ContaBancaria conta2 = new ContaBancaria("Hyakimaru", 67890);


        conta1.depositar(500);
        conta1.exibirInformacoes();

        conta1.sacar(200);
        conta1.exibirInformacoes();

        conta1.sacar(400);
        conta1.exibirInformacoes();


        conta2.depositar(1000);
        conta2.exibirInformacoes();

        conta2.sacar(150);
        conta2.exibirInformacoes();
    }
}
