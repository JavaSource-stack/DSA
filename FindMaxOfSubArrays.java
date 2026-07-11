package DSA;

public class FindMaxOfSubArrays {
    static void main(String[] args) {
        int [] a={-1,2,3,3,4,5,-1};
        int st=0;
        int end=4;
        int sum=0;
        int newsum=0;
        for(int i=0;i<a.length;i++) {
            newsum = sum;
            st = i;
            sum = 0;
            if (end <= a.length) {
                while (st < end) {
                    sum += a[st];
                    st++;
                }
                sum = Math.max(newsum, sum);
                end++;
            }
            else {
                break;
            }
        }
        System.out.println(newsum);
        //  optimized approach sliding window concept
        int [] b={-1,2,3,3,4,5,-1};
        int i=0,j=0;
        int ends=b.length;
        int s=0;
        int k=4;
        int m=Integer.MIN_VALUE;
        while(j<ends){
                s=s+b[j];
                if(j-i+1<k){
                    j++;
                }
                else if(j-i+1==k){
                    m=Math.max(m,s);
                    s=s-b[i];
                    i++;
                    j++;
                }
        }
        System.out.println(m);
    }
}
