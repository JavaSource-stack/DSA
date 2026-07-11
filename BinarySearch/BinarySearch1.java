package DSA.BinarySearch;

public class BinarySearch1 {
    static void main(String[] args) {
        int [] a={-1,0,3,5,9,12};
        int target =9;
        int mid;
        int st =0;
        int end = a.length-1;
        while(st<=end){
            mid = (st+end)/2;

            if(a[mid]==target){
                System.out.println(mid);
                break;
            }
            else if(a[mid]<target){
                st= mid+1;
            }
            else{
                end = mid-1;
            }
        }
        System.out.println(-1);
    }
}
