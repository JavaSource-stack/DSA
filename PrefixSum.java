package DSA;

public class PrefixSum {
    static void main(String[] args) {
        // Ques-> Divide array in 2 subarray with equal sum
        int [] a={1,7,3,6,5,6};
        int sum=0;
        for(int i=0;i<a.length;i++){
            sum+=a[i];
        }
        int prefixsum=0;
        int mid=0;
        for(int i=0;i<a.length;i++){
               prefixsum+=a[i];
             int ans=sum-prefixsum;
               if(ans==prefixsum){
                   mid=i;
               }
        }
        System.out.println(mid);
    }
}
