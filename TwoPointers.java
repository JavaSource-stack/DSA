package DSA;

import java.util.Arrays;

public class TwoPointers {
    static void main(String[] args) {
        int [] arr={0,1,0,1,1};
        int left=0;//
        int right=arr.length-1;
        while(left<right){
            if(arr[left]==1 && arr[right]==0){  // if(arr[left] ==0 && arr[right]==1)
                int temp=arr[right];              // int temp = arr[right]
                 arr[right] = arr[left];           // arr[right]=arr[left]
                 arr[left]=temp;                    // arr[left]=temp
                 right--;                            // right--
                 left++;                               // left ++
            }

            if(arr[left]==0){
                left++;
            }
            if(arr[right]==1){
                right--;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
