class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        int ans = 0;
        for (int num : nums) {
            if (!set.contains(num - 1)) {
                int currentNum = num;
                int temp = 1;
                while (set.contains(currentNum + 1)) {
                    currentNum++;
                    temp++;
                }
                if (ans < temp) {
                    ans = temp;
                }
            }
        }
        return ans;
    }
}
