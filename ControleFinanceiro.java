import java.util.Scanner;
public class ControleFinanceiro {
    public static void main(String args[]) {

        Scanner sc_sal = new Scanner(System.in);
        Scanner sc_desp = new Scanner(System.in);
        Scanner sc_vald = new Scanner(System.in);
        
        
        double val_despesa = 0.00;    
        double salario = 0.00;
        String desc_despesa = "";        

        System.out.println("Qual o seu Salário (Coloque em números)");
        salario = sc_sal.nextInt();

        System.out.println("Qual a descrição da sua despesa?");
        desc_despesa = sc_desp.nextLine();

        System.out.println("Qual o valor da sua despesa?");
        val_despesa = sc_vald.nextInt();
        
        
        
        
        
        

}
    }
