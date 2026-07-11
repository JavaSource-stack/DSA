package DSA.HashMap;

import java.util.HashMap;

public class MaximumSumOfDistinctSubarray {
    static void main(String[] args) {
        int [] nums ={9, 18, 10, 13, 17, 9, 19, 2, 1, 18};
        int j=0;
        int i=0;
        int sum=0;
        int k=5;
        int maxsum=Integer.MIN_VALUE;
        HashMap<Integer,Integer> map = new HashMap<>();
          while (j < nums.length) {
              if (!map.containsKey(nums[j])) {
                  map.put(nums[j], map.getOrDefault(nums[j],0)+1);
                  sum += nums[j];
                  if (j - i + 1 < k) {
                      j++;
                  } else if (j - i + 1 == k) {
                      maxsum = Math.max(maxsum, sum);
                      sum -= nums[i];
                      i++;
                      j++;
                  }
              }
              else {
                  while (map.containsKey(nums[j])) {
                      map.put(nums[i], map.get(nums[i]) - 1);
                      if (map.get(nums[i]) == 0) {
                          map.remove(nums[i]);
                      }   // left wala element hata
                      sum -= nums[i];        // sum se bhi hata
                      i++;                   // window shrink
                  }
                  map.put(nums[j], map.getOrDefault(nums[j], 0) + 1);
                  sum += nums[j];

                  if (j - i + 1 == k) {
                      maxsum = Math.max(maxsum, sum);
                      map.put(nums[i], map.get(nums[i]) - 1);
                      if (map.get(nums[i]) == 0) {
                          map.remove(nums[i]);
                      }
                      sum -= nums[i];
                      i++;
                  }

                  j++;


              }
          }

        // optimised approach

        System.out.println(maxsum);
    }
}
