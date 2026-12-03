import java.util.Scanner;

public class Main{
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("======== Caixa Eletrônico ========");
        System.out.println("Selecione uma opção:");
        System.out.println("1 - Consultar saldo");
        System.out.println("2 - Depositar Dinheiro");
        System.out.println("3 - Sacar dinheiro");
        System.out.println("4 - Sair");

        String opcao = scanner.nextLine();

        if (opcao.equals("1")) {
            System.out.println("Digite sua senha:");
            String senha = scanner.nextLine();

            if (senha.equals("tecnologia")) {
                System.out.println("Seu saldo é: 75262.97");
            } else {
                System.out.println("Senha incorreta");

            }
        }if (opcao.equals("2")) {
            System.out.println("Digite sua senha");
            String senh = scanner.nextLine();


            if (senh.equals("tecnologia")) {
                System.out.println("Quanto você deseja depositar?");
                double deposito = Double.parseDouble(scanner.nextLine());

                System.out.println("Depósito de R$ " + deposito + " feito com sucesso");

            } else {
                System.out.println("Senha incorreta");
            }
        }

            if (opcao.equals("3")){
                System.out.println("Digite sua senha:");
                String sen = scanner.nextLine();

                if (sen.equals("tecnologia")){
                    System.out.println("Quanto você deseja sacar?");
                    double saque = Double.parseDouble(scanner.nextLine());

                    System.out.println("Saque de R$ " + saque + " feito com sucesso");

                } else{
                    System.out.println("Senha incorreta");
                }

            }

            if (opcao.equals("4")){
                System.out.println("Encerrando sistema...");
            }


            scanner.close();




    }
}
