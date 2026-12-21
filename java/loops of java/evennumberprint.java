import java.util.Scanner;
public class evennumberprint {
    public static void main (String args[])
    {
        int n;
    Scanner sc = new Scanner(System.in);
    System.out.println("Please enter your number");
     n = sc.nextInt();
    for (int i=1;i<=n;i++)
    {
        if (i%2==0)
            System.out.println(i);
    }
    sc.close();
    }
}
