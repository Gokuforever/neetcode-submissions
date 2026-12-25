class Solution {
    public int search(int[] nums, int target) {
        int pivot = getPivotPosition(nums);
        if (nums[pivot] <= target && target <= nums[nums.length - 1]) {
            return performBinarySearch(nums, pivot, nums.length - 1, target);
        } else {
            return performBinarySearch(nums, 0, pivot, target);
        }
    }

    public int getPivotPosition(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > nums[right]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    public int performBinarySearch(int[] nums, int left, int right, int target) {
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[mid] > target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return -1;
    }
}
