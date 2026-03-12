//***********************
//Dados iniciais do cliente:

//: Jacqueline Oliveira
//Tipo conta: Corrente
//Saldo inicial: R$ 2500,00
// ***********************

//Operações

//1- Consultar saldos
//2- Receber valor
//3- Transferir valor
//4- Sair

//Digite a opção desejada:

//colocar o while, em que se a opcao for de um 1 3, ao final da operacao, as perguntas devem retornar


import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        String nome = "Lionel Messi";
        String tipoConta = "Corrente";
        int saldoInicial = 1500;
        int opcao = 1;
        int recebimento;
        int pix;

        do{

        System.out.println("Nome: " + nome);
        System.out.println("Tipo de conta: " + tipoConta);
        System.out.println("Saldo inicial: " + saldoInicial);
        System.out.println("Digite 1 para consulta de saldo");
        System.out.println("Digite 2 para receber valor");
        System.out.println("Digite 3 para transferir valor");
        System.out.println("Digite 4 para sair");
        opcao = leitura.nextInt();




            if (opcao == 1) {
                System.out.println("Saldo: " + saldoInicial);
            } else if (opcao == 2) {
                System.out.println("Digite o valor que quer receber:");
                recebimento = leitura.nextInt();
                saldoInicial = saldoInicial + recebimento;
                System.out.println("Seu novo saldo eh: " + saldoInicial);
            } else if (opcao == 3) {
                System.out.println("Digite o valor do pix");
                pix = leitura.nextInt();
                if (pix <= saldoInicial) {
                    saldoInicial = saldoInicial - pix;
                    System.out.println("Pix feito! Seu novo saldo eh de " + saldoInicial);
                } else if (pix > saldoInicial) {
                    System.out.println("Seu saldo nao permite a transferencia.");
                }

                }




        } while (opcao != 4);

        System.out.println("Operacao finalizada.");




    }
}
