package DSA;

import java.util.Arrays;
import java.util.Scanner;

public class BasicArrayInput {
    static void main(String[] args) {
        int [] arr = new int [10];
        Scanner sc= new  Scanner(System.in);

        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));
    }
}
