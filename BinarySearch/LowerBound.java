package DSA.BinarySearch;

public class LowerBound {
    static void main(String[] args) {
        int [] a = {1,2,2,3};
        int st=0;
        int end = a.length-1;
        int mid ;
        int target=3;
        int indx=0;
        int m=0;
        while (st<=end){
            mid =(st+end)/2;
            if(a[mid]>=target){
                indx=mid;
                end = mid-1;
            }
            else if(a[mid]<target){
                st=mid+1;
            }
            else{
                end= mid-1;
            }
        }
        System.out.println(indx);
    }
}
