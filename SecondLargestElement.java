package DSA;

public class SecondLargestElement {
    static void main(String[] args) {
        int [] a = {0,2,3,10,11,12,5};
        int smallest=Integer.MAX_VALUE;
        int secondSmallest=Integer.MAX_VALUE;
        int Largest =Integer.MIN_VALUE;
        int secondLargest=Integer.MIN_VALUE;
        for(int i=0;i<a.length;i++){
            if(a[i]<= smallest){
                secondSmallest=smallest;
                smallest=a[i];
            }
            if(a[i]<secondSmallest && a[i] !=smallest){
                secondSmallest=a[i];
            }

            if(a[i]>Largest){
                secondLargest=Largest;
                Largest=a[i];
            }
            if(a[i]>secondLargest && a[i] !=Largest){
                secondLargest=a[i];
            }
        }
        System.out.println(secondSmallest);
     System.out.println(secondLargest);
        

    }
}
