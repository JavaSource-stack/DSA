package DSA.BinarySearch;

public class SearchInsertPosition {
    static void main(String[] args) {
        int[] nums = {1,3,5,6};
        int target = 7;
        int mid;
        int st = 0;
        int end = nums.length - 1;
            while (st <= end) {
                mid = (st + end) / 2;

                if (nums[mid] == target) {
                    System.out.println(mid);
                } else if (nums[mid] < target) {
                    st = mid + 1;
                } else {
                    end = mid - 1;

                }
            }
        System.out.println(st);
    }
}
