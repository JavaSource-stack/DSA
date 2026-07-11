package DSA;

import java.util.Arrays;

public class LexicographicalOfDigits {
    static void main(String[] args) {
        int n=12;
        int count = (int) Math.log10(n);
      int [] arr= new int [count+1];
      for(int i=0;i<arr.length;i++){
          int c= (int)Math.pow(10,count);
          arr[i]=n/c;
          n=n%c;
          count--;
      }
        int end = arr.length - 1;
        int min = 0;

        while (end > 0) {
            if (arr[end] > arr[end - 1]) {
                min = end - 1;
                break;
            }
            end--;
        }

        if(end == 0){
            int l = 0, r = arr.length - 1;
            while(l < r){
                int t = arr[l];
                arr[l] = arr[r];
                arr[r] = t;
                l++;
                r--;
            }
            System.out.println(-1);
            return ;   // 🔥 IMPORTANT
        }

        int pivotIndex = min;

        int nextIndex = arr.length - 1;
        while(arr[nextIndex] <= arr[pivotIndex]){
            nextIndex--;
        }


        int temp = arr[nextIndex];
        arr[nextIndex] = arr[pivotIndex];
        arr[pivotIndex] = temp;

        int l = pivotIndex + 1;
        int r = arr.length - 1;

        while (l < r) {
            int t = arr[l];
            arr[l] = arr[r];
            arr[r] = t;
            l++;
            r--;
        }
        System.out.println(Arrays.toString(arr));
        int num = 0;

        for(int i = 0; i < arr.length; i++){
            num = num * 10 + arr[i];
        }
        System.out.println(num);


    }
}
