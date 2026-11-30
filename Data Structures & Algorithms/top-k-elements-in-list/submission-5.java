class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for(int num:nums){
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }    

        List<List<Integer>> buckets = new ArrayList<>(nums.length + 1);
        for (int i = 0; i <= nums.length; i++) {
            buckets.add(new LinkedList<>());
        }

        for (Integer num : frequencyMap.keySet()) {
            buckets.get(frequencyMap.get(num)).add(num);
        }

        int[] res = new int[k];

        for (int i = nums.length; i > 0 && k > 0; i--) {
            List<Integer> elements = buckets.get(i);
            
                for (int num : elements) {
                    res[k-1] = num;
                    k--;
                    if (k == 0) {
                        break;
                    }
                }
        }

        return res;
        
    }
}
