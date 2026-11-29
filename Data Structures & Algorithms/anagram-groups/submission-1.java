class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for(String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String sortedChars = new String(chars);
            if (!map.containsKey(sortedChars)) {
                map.put(sortedChars, new ArrayList<>());
            }
            map.get(sortedChars).add(s);
        }
        return new ArrayList<>(map.values());
    }
}
