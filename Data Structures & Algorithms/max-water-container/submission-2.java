class Solution {
    public int maxArea(int[] heights) {
        int left = 0;
        int right = heights.length-1;
        int max = Integer.MIN_VALUE;

        while(left<right){
            if(heights[left]<heights[right]){
                int area = heights[left]*(right-left);
                max = Math.max(area,max);
                left++;

            }
            else {
                int area = heights[right]*(right-left);
                max = Math.max(area,max);
                right--;

            }
        }

        return max;
        
    }
}
