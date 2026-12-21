import java.util.Scanner;
public class gp {
    public static void main (String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("please enter the number of terms");
        int a=1;
        int r=2;
        int n;
        n=sc.nextInt();
       for(int i=1;i<=n;i++)
       {
        System.out.println(a);
        a=a*r;
       }
       sc.close();
    }
}
