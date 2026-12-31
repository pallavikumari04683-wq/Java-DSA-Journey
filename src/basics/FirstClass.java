package basics;

import java.util.Scanner;

class FirstClass {
    public static void main(String[] args){
        //OUTPUT
        System.out.println("Welcome to Programming! We are learning DSA in Java");
        //INPUT
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        sc.nextLine(); //CLEARS THE LEFTOVER ENTER KEY
        System.out.println("Multiplication: "+a*b);
        System.out.println("Subtraction: "+(a-b));
        System.out.println("Addition: "+(a+b));
        System.out.println(("Division: "+(a/b)));
        System.out.println("*\n**\n***\n****");
        System.out.println("Enter : ");
        String c = sc.nextLine();
        System.out.println(c);
        //VARIABLES
        String name = "Pallavi";
        System.out.println(name);
    }
}
