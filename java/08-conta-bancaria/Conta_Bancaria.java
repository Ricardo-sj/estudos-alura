import java.util.Scanner;

public class Conta_Bancaria {
    public static void main(String[] args) {

            String nome = "Iron Man"; //Fase 01
            String tipoConta = "Corrente";
            String nomeDoBanco = "Caixa";
            double saldo = 1599.99;
            int opcao = 0;

            System.out.println("*****************************************"); // Fase 02
            System.out.println("\nNome do cliente: " + nome);
            System.out.println("Tipo da Conta: " + tipoConta);
            System.out.println("Nome do banco: " + nomeDoBanco);
            System.out.println("Saldo: " + saldo);
            System.out.print("\n***************************************");

            String menu = """ 
                     ** Digite sua opção **
                     1 - consultar saldo
                     2 - Transferir saldo
                     3 - Receber valos
                     4 - Sair\s
                    """; // fase 03 Textblock roda o menu de opções

            Scanner leitura = new Scanner(System.in); // Scanner ler o que o usuário digita no teclado

            while (opcao != 4) { //fase 04
                System.out.println(menu);
                opcao = leitura.nextInt(); // pausa o programa e lê o número digitado pelo usuário.

                if (opcao == 1) {
                    System.out.println("O saldo atualizado é: " + saldo);
                }else if (opcao == 2) {
                        System.out.println("Qual o valor que deseja transferir?");
                        double valor = leitura.nextDouble();
                        if (valor > saldo) {
                            System.out.println("Não há saldo para realizar a tranferência");
                        }else {
                            saldo -= valor;
                            System.out.println("Novo saldo" + saldo);
                        }
                    }else if (opcao == 3) {
                        System.out.println("Valor recebido ");
                        double valor = leitura.nextDouble();
                        saldo += valor;
                        System.out.println("Novo saldo" + saldo);
                    }else if (opcao != 4) {
                        System.out.println("Opção inválida");
                    }
                }
            }
        }