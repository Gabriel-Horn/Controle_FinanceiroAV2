import java.util.Scanner;
public class ControleFinanceiro {
    public static void main(String args[]) {

        Scanner sc_sal = new Scanner(System.in);
        Scanner sc_desp = new Scanner(System.in);
        Scanner sc_vald = new Scanner(System.in);
        Scanner sc_opcao = new Scanner(System.in);
        Scanner sc_descmeta = new Scanner(System.in);
        Scanner sc_valmeta = new Scanner(System.in);
        Scanner sc_opcaometa = new Scanner(System.in);
        
        
        
        double val_despesa = 0.00;    
        double salario = 0.00;
        String desc_despesa = "";
        double val_meta = 0.00;
        String desc_meta = "";  
              

        System.out.println("Qual o seu Salário (Coloque em números)");
        salario = sc_sal.nextInt();

        System.out.println("Qual a descrição da sua despesa?");
        desc_despesa = sc_desp.nextLine();

        System.out.println("Qual o valor da sua despesa?");
        val_despesa = sc_vald.nextInt();

        System.out.print("Deseja pagar a despesa [" + desc_despesa
                + "] de R$ " + val_despesa
                + "? (1-Sim / 2-Não): ");
        int opcao = sc_opcao.nextInt();

        if (opcao == 1) {

            if (salario >= val_despesa) {

                salario = salario - val_despesa;
               

                System.out.println("Despesa paga com sucesso!");
                System.out.println("Saldo Atual: R$ " + salario);

            } else {
                System.out.println("Saldo insuficiente.");
            }

        } else {
            System.out.println("Pagamento cancelado.");
        }

        System.out.println("Qual a descrição da sua meta ou objetivo financeiro?");
        desc_meta = sc_descmeta.nextLine();

        System.out.println("Qual o valor?");
        val_meta = sc_descmeta.nextInt();
        
        System.out.print("Deseja guarda uma parte da receita para a meta? [" + desc_meta
                + "] de R$ " + val_meta
                + "? (1-Sim / 2-Não): ");
        
        int opcao_meta = sc_opcaometa.nextInt();

        if (opcao_meta == 1) {

            if (salario >= val_meta) {

                salario = salario - val_meta;
               

                System.out.println("Valor guardado com sucesso!");
                System.out.println("Saldo Atual: R$ " + salario);

            } else {
                System.out.println("Saldo insuficiente.");
            }

        } else {
            System.out.println("Pagamento cancelado.");
        }


        
        
        
        
        
        

}
    }
