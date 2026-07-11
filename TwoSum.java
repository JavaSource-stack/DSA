package DSA;

public class TwoSum {
    static void main(String[] args) {
        int [] a={0,2,3,4,6,8};
        int n=5;
        int i=0;
        int j=a.length-1;
        int sum=0;
       while(i<j){
           sum =a[i]+a[j];
           if(sum==n){
               System.out.println(i+","+j);
               break;
           }
           else if(sum>n){
               j--;
           }
           else if (sum<n){
               i++;
           }
       }

    }
}
