package DSA.BinarySearch;

public class FloorAndCeil {
    static void main(String[] args) {
        int [] a = {3,4,4,7,8,10};
        int x=8;
        int st=0;
        int end=a.length-1;
        int mid;
        int l=0;
        while(st<=end){
            mid=(st+end)/2;
            if(a[mid]<=x){
                l=Math.max(l,a[mid]);
                st= mid+1;
            }
            else if(a[mid]<x){
                st= mid+1;
            }
            else{
                end = mid-1;
            }
        }
        System.out.println(l);
    }

}
