package practice;

import java.util.Scanner;

public class Practice4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][] nums = new int[rows][cols];
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                nums[i][j] = sc.nextInt();
            }
        }
        //1. Search an element x in a given 2D Array
//        int  x = sc.nextInt();
//        for(int i=0; i<rows; i++){
//            for(int j=0; j<cols; j++){
//                if(nums[i][j]==x){
//                    System.out.println("x found at index: "+ i + "," + j);
//                }
//            }
//        }

//        System.out.println("The transpose of the given matrix is: ");
//        //2. Transpose of a matrix
//        for(int j=0; j<cols; j++) {
//            for (int i = 0; i < rows; i++) {
//                System.out.print(nums[i][j] + " ");
//            }
//            System.out.println();
//        }
        //3. To print spiral order of matrix
        System.out.println("The Spiral Order Matrix is: ");
        int rowStart = 0;
        int rowEnd = rows-1;
        int colStart = 0;
        int colEnd = cols-1;

        while(rowStart<=rowEnd && colStart<=colEnd){
            //1
            for(int col=colStart; col<=colEnd; col++){
                System.out.print(nums[rowStart][col]+" ");
            }
            rowStart++;
            //2
            for(int row=rowStart; row<=rowEnd; row++){
                System.out.print(nums[row][colEnd]+" ");
            }
            colEnd--;
            //3
            for(int col=colEnd; col>=colStart; col--){
                System.out.print(nums[rowEnd][col]+" ");
            }
            rowEnd--;
            //4
            for(int row=rowEnd; row>=rowStart; row--){
                System.out.print(nums[row][colStart]+" ");
            }
            colStart++;

            System.out.println();
        }
    }
}
