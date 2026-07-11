package DSA.BinarySearch;

public class FindUniqueElement {
    static void main(String[] args) {
        int [] nums ={1,1,2,3,3,4,4,8,8};
        int st=0;
        int end=nums.length-1;
        int mid;
        int n= nums.length;
        while(st<=end){
            mid=(st+end)/2;
            int right=(mid+1)%n;
            int left=(mid+n-1)%n;
            if(nums[mid]!=nums[right] && nums[left]!=nums[mid]){
                System.out.println(nums[mid]);
                break;
            }
            else if(mid%2==0) {
                if (nums[mid] == nums[mid + 1]) {
                    st = mid + 1;
                }
                else{
                    end=mid;
                }
            }
            else {
                if(nums[mid]==nums[mid-1]){
                    st=mid+1;
                }
                else{
                    end=mid;
                }
            }
        }
        System.out.println(-1);
    }
}
