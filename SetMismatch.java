package DSA;

import java.util.Arrays;

public class SetMismatch {
    static void main(String[] args) {
        int [] nums={1,5,3,2,2,7,6,4,8};
        int misindx=0;
        int duplicatenum=0;
        int [] b= new int[2];
        int x=1;
        Arrays.sort(nums);
        int sum=0;
        for (int i=0;i<nums.length-1;i++){
            if(nums[i]==nums[i+1]){
                duplicatenum=nums[i+1];
            }
        }
        for(int i=0;i<nums.length;i++){
            misindx=nums[i];
            if((misindx^x)==0){
                misindx=0;
            }
            else if((nums[i]^x)!=0){
              x--;
            }

        }
        b[0]=duplicatenum;
        b[1]=misindx;
        System.out.println(Arrays.toString(b));

    }
}
