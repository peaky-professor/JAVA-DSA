import java.util.Scanner;
public static void main (String args[])
    {
Scanner sc = new Scanner(System.in);
System.out.println("Please enter your number");
int count=0;
int n;
n=sc.nextInt();
 for (n=1;n!=0;n/=10)
 {
    count++;
        System.out.println("your dgits of number is" +count);
    }
    sc.close();
    }
