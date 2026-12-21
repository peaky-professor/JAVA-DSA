import java.util.Scanner;
public class oddeven {
    public static void main (String args[])
    {
        int a;
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter your number");
        a=sc.nextInt();
        if (a%2==0)
            System.out.println("it is even");
        else 
            System.out.println("It is odd");
        sc.close();
    }
    
}
