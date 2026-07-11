package DSA;

import java.util.Arrays;

public class MoveZeroes {
    static void main(String[] args) {
        int [] a={0,6,0,3,12};
       int i=0;
       for(int j=0;j<a.length;j++){
           if(a[j]!=0){
               int temp =a[i];
               a[i]=a[j];
               a[j]=temp;
               i++;
           }
       }
        System.out.println(Arrays.toString(a));
    }
}
