package basics;

import java.util.Scanner;

public class ThirdClass {
    public static void main(String[] args) {
        for(int i =1; i<=10; i++){
            System.out.println("Hello");
        }
        for(int n=0; n<=10; n++){
            System.out.println(n);
        }
        int p =0;
        while(p<=10) {
            System.out.println(p);
            p++;
        }
        int s=0;
        do{
            System.out.println(s);
            s++;
        }while(s<=10);
        //SUM OF FIRST N NATURAL NUMBERS
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of N: ");
        int N = sc.nextInt();
        int sum=0;
        for(int j=1; j<=N; j++){
            sum +=j;
        }
        System.out.println(sum);
//PRINT TABLE
        for(int k=1; k<=10; k++){
            System.out.println(N*k);

        }

    }
}
