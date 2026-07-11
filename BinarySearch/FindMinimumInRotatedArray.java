package DSA.BinarySearch;

import java.util.Arrays;

public class FindMinimumInRotatedArray {
    static void main(String[] args) {
        int [] nums ={7,8,1,2,3,3,3,4,5,6};
        Arrays.sort(nums);
        int st=0;
        int end = nums.length-1;
        int mid;
        int target=10;
        while(st<=end){
            mid=(st+end)/2;
            if(nums[mid]==target){
                System.out.println(true);
                break;
            }
            else if(nums[mid]<=target){
                st=mid+1;
            }
            else{
                end=mid-1;
            }
        }
        System.out.println(false);
    }
}
