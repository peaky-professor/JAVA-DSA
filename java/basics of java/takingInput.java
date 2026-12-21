 import java.util.Scanner;
 class takingInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("please enter your number");
        int a = sc.nextInt();
        System.out.println("this is your number " +a);
        sc.close();
    }
}
