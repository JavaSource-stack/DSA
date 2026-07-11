package DSA;

import java.util.Arrays;

public class InsertAtEndOfArray {
    static void main(String[] args) {
        int [] arr = {1,3,4,5,6,7};
        int size = arr.length; // size=6
          int [] array =new int [size+1];
          for(int i=0;i<size;i++){
              array[i]=arr[i];
          }
          // insert element at the end
           array[size]=90;

        System.out.println(Arrays.toString(array));
    }
}
