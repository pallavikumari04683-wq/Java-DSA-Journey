package functions;

import java.util.Scanner;

public class SecondClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        if(age>18){
            System.out.println("You are an adult.");
        }
        else {
            System.out.println("You are children.");
        }
        System.out.print("Enter a Number: ");
        int n = sc.nextInt();
        if(n%2==0){
            System.out.println("Even");
        }
        else {
            System.out.println("Odd");
        }
        int button = 2;
        switch (button) {
            case 1:
                System.out.println("Hello");
            break;
            case 2:
                System.out.println("Namaste");
            break;
            case 3:
                System.out.println("Bonjour");
            break;
            default:
                System.out.println("Invalid button");



        }
    }
}
