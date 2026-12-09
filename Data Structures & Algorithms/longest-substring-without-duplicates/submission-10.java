class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int right = 0;
        int max = 0;

        StringBuilder st = new StringBuilder();

        while (right < s.length()) {
            if (st.indexOf(String.valueOf(s.charAt(right))) == -1) {
                st.append(s.charAt(right));
                right++;
            } else {
                max = Math.max(max, st.length());
                st.deleteCharAt(0);
                left++;
            }
        }

        max = Math.max(max, st.length());
        return max;
    }
}