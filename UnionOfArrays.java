package DSA;

import java.util.Arrays;

public class UnionOfArrays {

    static void main(String[] args) {
        int [] a ={1,2,3,4,5,6,7,8,9,10};
        int [] b= {2,3,4,4,5,11,12};
        int  i=0;
        int j=0;
        int k=0;
        int n=a.length+b.length;
        int [] c= new int[n];
        while(i<a.length && j<b.length){
            // condition first 
            if (a[i]<b[j]) {
                // also check  if there is not any duplicate occurs
                if(c[k]!=b[j]){
                    c[k]=a[i];
                    k++;
                }
                i++;
            }
            // condition second
            else if (b[j]<a[i]) {
                // also check  if there is not duplicate occurs
                if(c[k]!=a[i]){
                    c[k]=b[j];
                    k++;
                }
                j++;
                
            }
            else if (a[i]==b[j]){
                c[k]=a[i];
                i++;
                j++;
                k++;
            }
        }
        while(i<a.length){
            if(c[k-1]!=a[i]){
                c[k]=a[i];
              k++;
            }
            i++;
        }

        while(j<b.length){
            if(c[k-1]!=b[j]){
                c[k]=b[j];
                k++;
                j++;
            }
        }
        System.out.println(Arrays.toString(c));
    }
}
