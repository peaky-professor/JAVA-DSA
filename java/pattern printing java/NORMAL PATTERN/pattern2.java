import java.util.Scanner;
public class pattern2 {
    public static void main (String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the number of rows");
        int n = sc.nextInt();
         System.out.println("Please enter the number of columns");
         int q=sc.nextInt();
        for (int i=1;i<=n;i++)
        {
            for (int j=1;j<=q;j++)
            {
                System.out.print(+j +" ");
        }
        System.out.println(" ");
    }
    sc.close();
    }
}
