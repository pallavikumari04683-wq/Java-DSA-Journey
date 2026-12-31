package practice;

import java.util.Scanner;

public class PracticeSheet1 {
    //1. average of 3 number
//    public static int average(int a, int b, int c){
//        int avg = (a+b+c)/3;
//        return avg;
//    }
//    public static void main(String[] args) {
//        Scanner sc =new Scanner(System.in);
//        System.out.print("Enter 1st no.: ");
//        int a = sc.nextInt();
//        System.out.print("Enter 2nd no.: ");
//        int b = sc.nextInt();
//        System.out.print("Enter 3rd no.: ");
//        int c = sc.nextInt();
//        System.out.println("Average = "+average(a,b,c));
//    }
    //2. sum of odd numbers
//    public static int sumOdd(int n){
//        int sum=0;
//        for(int i=1; i<=n; i++){
//            if(i%2!=0){
//                sum+=i;
//            }
//        }
//        return sum;
//    }
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter the number: ");
//        int n = sc.nextInt();
//        System.out.println("Sum of odd number: "+sumOdd(n));
//
//    }
    //3. greater of two number
//    public static void greaterNo(int a, int b){
//        if(a>b){
//            System.out.println("First number is greater");
//        }
//        else{
//            System.out.println("Second number is greater");
//        }
//    }
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter first number: ");
//        int a = sc.nextInt();
//        System.out.print("Enter second number: ");
//        int b = sc.nextInt();
//        greaterNo(a,b);
//    }
    //4. circumference of a circle
//    public static float circumferenceCircle(float r){
//        double cir = 2*3.14*r;
//        return (float) cir; //type casting
//    }
//    public static void main(String[] args){
//        Scanner sc  =new Scanner(System.in);
//        System.out.print("Enter the value of radius: ");
//        float r = sc.nextFloat();
//        System.out.println(circumferenceCircle(r));
//
//    }
    //5. check eligibility for voting
//    public static void checkEligibility(int age){
//        if(age>18){
//            System.out.println("Eligible for voting.");
//        }
//        else {
//            System.out.println("Not eligible.");
//        }
//    }
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter your age: ");
//        int age = sc.nextInt();
//        checkEligibility(age);
//    }
    //6. infinite loop using do-while
//    public static void main(String[] args) {
//        do {
//            System.out.println("Infinite");
//        }while(true);
//    }
    //7.+ve,-ve,zero
//    public static void main(String[] args) {
//        int positive=0, negative=0, zero=0;
//        System.out.println("Press 1 to continue & 0 to stop");
//        Scanner sc = new Scanner(System.in);
//        int input = sc.nextInt();
//        while(input==1){
//            System.out.println("Enter a number: ");
//            int n = sc.nextInt();
//            if(n>0){
//                positive++;
//            }
//            else if(n<0){
//                negative++;
//            }
//            else{
//                zero++;
//            }
//            System.out.println("Press 1 to continue & 0 to stop");
//            input = sc.nextInt();
//        }
//        System.out.println("Positives: "+positive);
//        System.out.println("Negatives: "+negative);
//        System.out.println("Zero: "+zero);
//
//    }
    //8. x^n
//    public static int power(int x, int n){
//        int result =1;
//        for(int i=0; i<n; i++){
//            result = result*x;
//        }
//        return result;
//    }
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the value of x: ");
//        int x = sc.nextInt();
//        System.out.println("Enter the value of n: ");
//        int n = sc.nextInt();
//        System.out.println(power(x,n));
//    }
    //9. GCD of two numbers
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        int n1 = sc.nextInt();
//        int n2 = sc.nextInt();
//        while(n1!=n2){
//            if(n1>n2){
//                n1 = n1-n2;
//            }
//            else{
//                n2 = n2-n1;
//            }
//        }
//        System.out.println("GCD is: "+n2);
//    }
    //10. Fibonacci
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a=0, b=1;

        for(int i=0; i<=n; i++){
            System.out.println(a+" ");
            int temp = a+b;
            a=b;
            b=temp;
        }
    }
}
