package DSA.BinarySearch;

public class FirstAndLastIndxTarget {
    static void main(String[] args) {
        int [] nums ={1,1,2,3,3,4,4,8,8};
        int target =5;
        int mid=0;
        int  st=0;
        int  end =nums.length-1;
        int indx1=-1;
        int indx2=-1;
        while(st<=end){
            mid=(st+end)/2;
            if(nums[mid]==target){
                 indx1=mid;
                 end = mid-1;
            }
            else if(nums[mid]<target){
                st=mid+1;
            }
            else{
                end=mid-1;
            }
        }
        st=0;
        end = nums.length-1;
        mid=0;
        while(st<=end){
            mid=(st+end)/2;
            if(nums[mid]==target){
                indx2=mid;
                st= mid+1;
            }
            else if(nums[mid]<target){
                st=mid+1;
            }
            else{
                end=mid-1;
            }
        }
        System.out.println(indx1+" "+indx2);
    }
}
