import java.util.Scanner;

public class swapping2numbers {
    public static void main (String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter 2 numbers");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int temp=0;
        System.out.println("The value before swapping of a is " + a + " and b is " + b);
        temp = a;
        a = b;
        b = temp;
        System.out.println("The value after swapping of a is " + a + " and b is " + b);
         sc.close();
    }
    
}
