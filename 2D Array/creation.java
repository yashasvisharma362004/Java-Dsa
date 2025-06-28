//package 2D Array;
import java.util.*;
public class creation {
    public static void main(String args[]){
        int rows = 3;
        int cols = 3;
        //int n = matrix.length;
        //int m = matrix[0].length;
        int matrix[][] = new int[3][3];
        Scanner sc = new Scanner(System.in);
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
            matrix[i][j] = sc.nextInt();
            }
        }
        //output
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}
