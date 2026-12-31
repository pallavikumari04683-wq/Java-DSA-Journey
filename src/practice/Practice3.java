package practice;

import java.util.Scanner;

public class Practice3 {
    public static void main(String[] args) {
        //Question 1-Take an array of names as input from the user and print them on the screen.
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int size = sc.nextInt();
//        String[] names = new String[size];
//        for(int i=0; i<size; i++){
//            names[i] = sc.nextLine();
//        }
//        for(int i=0; i<names.length; i++){
//            System.out.println(names[i]);
//        }
        //Question 2-Find the maximum & minimum number in an array of integers.
        int[] num = new int[size];
        for(int i=0; i<size; i++){
            num[i] = sc.nextInt();
        }
        // maximum and minimum value
//        int max = Integer.MIN_VALUE;
//        int min = Integer.MAX_VALUE;
//
//        for(int i=0; i<num.length; i++){
//            if(num[i]<min){
//                min = num[i];
//            }
//            if(num[i]>max){
//                max = num[i];
//            }
//        }
//        System.out.println("Max: "+max);
//        System.out.println("Min: "+min);
        //question 3-Take an array of numbers as input and check if it is an array sorted in ascending order.
        boolean isAscending = true;
        for(int i=0; i<num.length-1; i++){
            if(num[i]>num[i+1]){
                isAscending = false;
            }
        }
        if(isAscending){
            System.out.println("The array is sorted in ascending order");
        }else{
            System.out.println("The array is not sorted in ascending order");
        }
    }
}
