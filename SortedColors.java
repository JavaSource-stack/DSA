package DSA;

import java.util.Arrays;

public class SortedColors {
    static void main(String[] args) {
        int [] a={1,0,2,1,0};
        int i=0;
        int j=0;
       while(i<j){
            if(a[i]>a[j]){
                int temp=a[i];
                a[i]=a[j];
                a[j]=temp;
                i++;
            }
            j++;
        }
        System.out.println(Arrays.toString(a));
    }
}
