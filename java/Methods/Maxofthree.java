import java.util.Scanner;
public class Maxofthree {
    public static void main (String args[])
 {
    Scanner sc = new Scanner(System.in);
    System.out.println("Please enter the three numbers");
    int a,b,c;
    a=sc.nextInt();
    b=sc.nextInt();
   c=sc.nextInt();
 
   System.out.println("The maximum number is:" +(Math.max(Math.max(a, b), c)));
   sc.close();
 }    
}
