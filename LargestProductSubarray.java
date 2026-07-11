package DSA;

public class LargestProductSubarray {
    static void main(String[] args) {
        int [] a={1,2,-3,0,-4,-5};
        int j=0;
        int sum=1;
        int maxprod=Integer.MIN_VALUE;
        for(int  i=0;i<a.length;i++){
            sum=sum*a[i];
            maxprod=Math.max(maxprod,sum);
            if(sum==0){
                sum=1;
            }
        }
        sum=1;
        for(int i=a.length-1;i>=0;i--){
            sum=sum*a[i];
        maxprod=Math.max(maxprod,sum);
            if(sum==0){
                sum=1;
            }

        }
        System.out.println(maxprod);
    }
}
