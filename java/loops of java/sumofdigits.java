import java.util.Scanner;
public class sumofdigits {
    public static void main (String args[])
    {
        int sum=0;
        System.out.println("Please enter the number");
    Scanner sc=new Scanner(System.in);
    int a=sc.nextInt();
    for(;a!=0;a/=10)
    {
     sum+=a%10;

    }
    System.out.println("your sum of digits is " +sum);
    sc.close();
    }
}
