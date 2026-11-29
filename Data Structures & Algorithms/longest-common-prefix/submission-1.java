class Solution {
    public String longestCommonPrefix(String[] strs) {
        int smallestStr = 200;
        for (String str : strs) {
            if (str.length() < smallestStr) {
                smallestStr = str.length();
            }
        }

        StringBuilder builder = new StringBuilder();

        for (int i = 0; i < smallestStr; i++) {
            char curChar = strs[0].charAt(i);
            for (String str : strs) {
                if (curChar != str.charAt(i)) {
                    return builder.toString();
                }
            }
            builder.append(curChar);
        }

        return builder.toString();
    }
}