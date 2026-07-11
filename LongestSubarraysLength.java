package DSA;

public class LongestSubarraysLength {
    static void main(String[] args) {
        int [] a={-1,-1,1};
        int k=0;
        int count=0;
        int maxlength=Integer.MIN_VALUE;
        for(int i=0;i<a.length;i++){
          int sum=0;
            for(int j=i;j<a.length;j++){
                sum+=a[j];
                if(sum==k)
                count++;
            }
        }
        System.out.println(count);

    }
}
