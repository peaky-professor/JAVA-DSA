import java.util.Scanner;
public class reversal {
    public static void main (String args[])
    {
        int rev=0;
        System.out.println("Please enter the number you want to be reversed");
        Scanner sc = new Scanner(System.in);
        int a=sc.nextInt();
        for (;a!=0;a/=10)
        {
            int digit =a%10;
            rev=rev*10+digit;
        }
         System.out.println("The reversed number is " +rev);
         sc.close();
    }
}
