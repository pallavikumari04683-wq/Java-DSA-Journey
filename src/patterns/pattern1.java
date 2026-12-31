package patterns;

public class pattern1 {
    public static void main(String[] args) {
        int m=5;
        int n=4;
        //SOLID RECTANGLE
        for(int i=1; i<=n; i++){
            for(int j=1; j<=m; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
