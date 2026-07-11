package DSA.BinarySearch;

public class SqrtBinarySearch {
    static void main(String[] args) {
        // Nth Root of a Number using Binary Search
        //Problem Statement: Given two numbers N and M, find the Nth root of M. The nth root of a number M is defined as a number X when raised to the power N equals M. If the 'nth root is not an integer, return -1.
        int n= 2;
        int m=64;
        int st=1;
        int end=m;
        int mid;
        while(st<=end){
            mid=(st+end)/2;
            if(Math.pow(mid,n)==m){
                System.out.println(mid);
                break;
            }
            else if(Math.pow(mid,n)<m){
                st=mid+1;
            }
            else{
                end=mid-1;
            }
        }
        System.out.println(-1);
    }
}
