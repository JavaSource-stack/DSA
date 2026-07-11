package DSA;

public class ContainWithMostWater {
    static void main(String[] args) {
        int[] height={1,2,3,4,5};
        int st=0;
        int end=height.length-1;
        int maxarea=0;

        while(st<end){
            int distance=end-st;
            int area=distance*(Math.min(height[st],height[end]));
            maxarea=Math.max(area,maxarea);
            if(height[st]<height[end]){
                st++;
            }
            else if(height[st]>height[end]){
                end--;
            }
            else {
                st++;
            }
        }
        System.out.println(maxarea);

    }
}
