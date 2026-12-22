import java.util.Scanner;
public class hollowrectangle {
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
                if (i==1||j==1||i==n||j==q)
                
                System.out.print("* ");
                    else 
                 System.out.print("  ");
                }
                System.out.println(" ");
            }
            sc.close();
        }
    }
    

