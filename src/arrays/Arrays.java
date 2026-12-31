package arrays;

import java.util.Scanner;

public class Arrays {
    public static void main(String[] args) {
//        int[] marks = new int[3];
//        int marks[] = new int[3];
//        marks[0] = 44;
//        marks[1] = 55;
//        marks[2] = 92;
//        System.out.println(marks[0]);
//        int[] age = {18,19,20};
//        System.out.println(age[2]);
//        for(int i=0; i<3; i++){
//            System.out.println(marks[i]);
//        }
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size: ");
        int size = sc.nextInt();
        int[] num = new int[size];
        //For input elements of array
        for(int i=0; i<size; i++){
            num[i] = sc.nextInt();
        }
        // for displaying array element
        for(int i=0; i<size; i++){
            System.out.println(num[i]);
        }
    }
}
