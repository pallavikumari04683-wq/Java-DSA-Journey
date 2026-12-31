package functions;

import java.util.Scanner;

public class Function4 {
    public static void printFact(int n){
        if(n<0){
            System.out.println("Invalid");
            return;
        }
        int fact = 1;
        for(int i=n; i>=1; i--){
            fact = fact*i;
        }
        System.out.println(fact);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n=sc.nextInt();
        printFact(n);

    }
}
