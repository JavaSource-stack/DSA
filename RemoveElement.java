package DSA;

import java.util.Arrays;

public class RemoveElement {
    static void main(String[] args) {
        int [] nums={1,0,2,1,0};
        int val=0;
        int i=0;
        int count=0;
        for(int j=0;j<nums.length;j++) {
            if (nums[j] != val) {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i++;
            }
        }
        System.out.println(Arrays.toString(nums));
        for(int j=0;j<nums.length;j++){
            if(nums[j]==val){
                count++;
            }
        }
        System.out.println(count);
    }
}
