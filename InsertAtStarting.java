package DSA;

import java.util.Arrays;
import java.util.Scanner;

public class InsertAtStarting {
    static void main(String[] args) {
        Scanner  sc= new Scanner(System.in);
        System.out.println("Enter the number you want to insert at starting:");
        int n=sc.nextInt();
        int [] arr={1,2,4,5};
        int size = arr.length;
        int [] array = new int [size+1];
        for (int i=0;i<size;i++){
            array[i]=arr[i];
        }
        // insert at starting
        for(int i=0;i< array.length;i++){
            int temp =array[i];
            array[i]=n;
            n=temp;
        }
        System.out.println(Arrays.toString(array));
    }
}
