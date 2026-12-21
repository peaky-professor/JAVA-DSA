import java.util.Scanner;
public class profitloss {
    public static void main (String args[])
    {
        int cp,sp;
        Scanner sc=new Scanner (System.in);
        System.out.println("Please enter cost price");
        cp=sc.nextInt();
        System.out.println("Please enter selling price");
        sp=sc.nextInt();
        if (cp>sp) {
            System.out.println("you incurred loss");
        System.out.println(cp-sp);
        }
         else if (sp>cp) {
            System.out.println("you gained profit");
         System.out.println(sp-cp);
         }
         else if (sp==cp) {
            System.out.println("you gained my respect"); 
         }
    sc.close();
    }
    
}
