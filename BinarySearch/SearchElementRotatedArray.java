package DSA.BinarySearch;

public class SearchElementRotatedArray {
    public static int binary(int[] nums,int st,int end,int target){
        int mid;
        while(st<=end){
            mid=(st+end)/2;
            if(nums[mid]==target){
                return mid;
            }
            else if(nums[mid]<target){
                st=mid+1;
            }
            else{
                end=mid-1;
            }
        }
        return -1;
    }
    static void main(String[] args) {
        int [] nums= {1,1,2,2,2,0,0};
        int st=0;
        int end = nums.length-1;
        int n=nums.length;
        int target=0;
        int mid=0;
        int small=-1;
        while(st<=end){
            if(nums[st]<nums[end]){
                small = st;
                break;
            }
            mid=(st+end)/2;
            int right = (mid+1)%n;
            int left =(mid+n-1)%n;
            if(nums[st] == nums[mid] && nums[mid] == nums[end]){
                st++;
                end--;
                continue;
            }
            else if(nums[mid]<=nums[right] && nums[mid]<=nums[left]){
                small = mid;
                break;
            }
            else if(nums[st]<=nums[mid]){
                st=mid+1;
            }
            else {
                 end = mid-1;
            }
        }
        System.out.println(small);
        int r = binary(nums,small,n-1,target);
        int l = binary(nums,0,small-1,target);
        if(r>=0){
            System.out.println(true);
        }
        else if(l>=0){
            System.out.println(true);
        }
        else{
            System.out.println(false);
        }
    }
}
