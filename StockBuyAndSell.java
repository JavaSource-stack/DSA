package DSA;

public class StockBuyAndSell {
    static void main(String[] args) {
        int [] a={7,1,5,3,6,4};
       int min=Integer.MAX_VALUE;
       int profit=0;
       for(int i=0;i<a.length;i++){
          int currentProfit=a[i];
          if(currentProfit<min){
              min=currentProfit;
          }
          int maxProfit=a[i]-min;
          profit=Math.max(maxProfit,profit);
       }
        System.out.println(profit);
    }
}
