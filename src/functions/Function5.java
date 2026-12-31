package functions;

import java.util.Scanner;

public class Function5 {
//    public static void checkPrime(int n){
//        if(n<=1){
//            System.out.println("Not prime");
//            return;
//        }
//        for(int i=2; i*i<=n; i++){
//            if(n%i==0){
//                System.out.println("Not prime");
//                return;
//            }
//        }
//        System.out.println("Prime");
//    }
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter any number: ");
//        int n = sc.nextInt();
//        checkPrime(n);
//
//    }
//    public static void checkEven(int n){
//        if(n%2==0){
//            System.out.print("Even");
//            return;
//        }
//        System.out.print("Not Even");
//    }
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter the number: ");
//        int n = sc.nextInt();
//        checkEven(n);
//    }
    public static void table(int n){
        if(n<0){
            System.out.println("Invalid");
            return;
        }
        for(int i=1; i<=10; i++){
            System.out.println(n*i);
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int n = sc.nextInt();
        table(n);
    }
}
