package DSA;

import java.util.Arrays;

public class NextPermutation {
    public static void main(String[] args) {

        int[] a = {2,3,1,3,3};

        int end = a.length - 1;
        int min = 0;

        while (end > 0) {
            if (a[end] > a[end - 1]) {
                min = end - 1;
                break;
            }
            end--;
        }

        if(end == 0){
            int l = 0, r = a.length - 1;
            while(l < r){
                int t = a[l];
                a[l] = a[r];
                a[r] = t;
                l++;
                r--;
            }
            System.out.println(Arrays.toString(a));
            return;
        }

        int pivotIndex = min;

        int nextIndex = a.length - 1;
        while(a[nextIndex] <= a[pivotIndex]){
            nextIndex--;
        }


        int temp = a[nextIndex];
        a[nextIndex] = a[pivotIndex];
        a[pivotIndex] = temp;

        int l = pivotIndex + 1;
        int r = a.length - 1;

        while (l < r) {
            int t = a[l];
            a[l] = a[r];
            a[r] = t;
            l++;
            r--;
        }
        System.out.println(Arrays.toString(a));
    }
}
