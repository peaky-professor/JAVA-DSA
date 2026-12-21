import java.util.Scanner;
public class AP {
    public static void main (String args[])
    {
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter your number");
        n=sc.nextInt();
        for(int i=2;i<=3*n-1;i=i+3)
        {
        System.out.println(i);
        }
        sc.close();
    }
    
}
