class Solution {
    public int findMin(int[] nums) {
        int low = 0;
        int high = nums.length - 1;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] < nums[high]) {
                // Minimum is in the left half (including mid)
                high = mid;
            } else if (nums[mid] > nums[high]) {
                // Minimum is strictly in the right half
                low = mid + 1;
            } else {
                // Duplicate found; safely shrink the right boundary
                high--;
            }
        }

        return nums[low];
    }
}
