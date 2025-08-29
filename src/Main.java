import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter a number");

        int number = scanner.nextInt();

        if(number<=0){
            System.out.println("please enter positive number");
        }else if(number == 1){
            System.out.println("1 is not prime number ");
        }else {
            boolean isprime = true;
            for(int i = 2; i <= Math.sqrt(number);i++){
                System.out.println(Math.sqrt(number));
                if(number%i==0){
                    isprime=false;
                    System.out.println(isprime);
                    break;

                }
            }
            if(isprime){
                System.out.println(number+" is a prime number");
            }else {
                System.out.println(number+ " is not a prime number");
            }

        }
        scanner.close();
    }
}