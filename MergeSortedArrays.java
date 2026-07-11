package DSA;

import java.util.Arrays;

public class MergeSortedArrays {
    static void main(String[] args) {

// insertion
//     int x=0;
//     for(int i=st;i<end;i++){
//         if(nums1[i]==0){
//         nums1[i]=nums2[x];
//         x++;
//         }
//     }
//     // swap
//        Arrays.sort(nums1);
//
//        System.out.println(Arrays.toString(nums1));
        // optimized approach
        // Two  pointer
        int [] nums1= {1,2,4,5,6,0};
        int [] nums2={3};
        int  end=nums1.length;
        int st=end-nums2.length;
        int i=st-1;
        int j=nums2.length-1;
        int k=nums1.length-1;
        while(i >= 0 && j >= 0){
            if(nums2[j]>nums1[i]) {
                nums1[k] = nums2[j];
                j--;
                k--;
            }
           else{
                nums1[k]= nums1[i];
                i--;
                k--;
            }

        }
        while(j>=0){
            nums1[k]=nums2[j];
            k--;
            j--;
        }

        System.out.println(Arrays.toString(nums1));

    }
}
