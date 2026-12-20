class Solution {
    public int maxArea(int[] heights) {
        // we choose two numbers at index, that forms a container
        // the height of the container is minimum height between the 2 numbers
        // width is diff between the 2 indexes + 1
        int maxArea = 0;
        int left = 0;
        int right = heights.length - 1;

        while(left < right) {
            int leftH = heights[left];
            int rightH = heights[right];
            int minH = Math.min(leftH, rightH);
            int width = right - left;
            int area = minH * width;
            maxArea = Math.max(maxArea, area);

            if(leftH < rightH) {
                left++;
            } else {
                right--;
            }
        }

        return maxArea;
    }
}
