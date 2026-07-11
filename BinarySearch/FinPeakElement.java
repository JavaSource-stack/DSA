package DSA.BinarySearch;

public class FinPeakElement {
    static void main(String[] args) {
        int [] nums = { 1,2,3,4,5,6,7,8,5,1};
           int st=0;
           int end = nums.length-1;
           int mid;
           int n=nums.length;
           while(st<=end){
               mid=(st+end)/2;
               int right=(mid+1)%n;
               int left=(mid+n-1)%n;
               if(nums[mid]>nums[right] && nums[mid]>nums[left]){
                   System.out.println(mid);
                   break;
               }
               else if(nums[mid]<nums[right]){
                   st=mid+1;
               }
               else {
                   end=mid-1;
               }
           }
    }
}
