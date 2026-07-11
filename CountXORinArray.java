package DSA;

public class CountXORinArray {
    static void main(String[] args) {
        int [] a={5, 6, 7, 8, 9};
         int end=a.length;
         int k=6;
         int count =0;
         for(int i=0;i<a.length;i++){
             int sum=0;
             for(int j=i;j<a.length;j++){
                 sum^=a[j];
                 if(sum==k){
                     count++;
                 }
             }
         }
        System.out.println(count);
    }
}
