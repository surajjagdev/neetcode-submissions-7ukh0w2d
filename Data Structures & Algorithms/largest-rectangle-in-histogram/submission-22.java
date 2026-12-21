class Solution {
    public int largestRectangleArea(int[] heights) {
        // we can loop through all heights.
        // first thing is we can use a stack
        // everytime we see a height that is less than the last one, then we have to make rectangles
        // with existing heights. but we push our curr height to the stack and extend it from the min width

        // in the end if we keep getting increasing heights, we need to calc the recentage. min height being
        // whatever is remaining on the stack as height and lenght of heights - curr index

        // use a stack, keep track of the height and index
        ArrayDeque<ArrayList<Integer>> dq = new ArrayDeque<>();
        int maxArea = 0;

        for(int i = 0; i < heights.length; i++) {
            int currHeight = heights[i];
            int minWidth = i;

            while(!dq.isEmpty() && dq.peekLast().get(0) > currHeight) {
                Integer h = dq.peekLast().get(0);
                Integer lastIndex = dq.peekLast().get(1);
                dq.pollLast();

                int width = i - lastIndex.intValue();
                maxArea = Math.max(maxArea, h.intValue() * width);
                minWidth = Math.min(minWidth, lastIndex.intValue());
            }
            ArrayList<Integer> arr = new ArrayList<>();
            arr.add(currHeight);
            arr.add(minWidth);

            dq.offerLast(arr);
        }

        while(!dq.isEmpty()) {
            ArrayList<Integer> last = dq.pollLast();
            int h = last.get(0).intValue();
            int w = heights.length - last.get(1).intValue();
            maxArea = Math.max(maxArea, h * w);
        }

        return maxArea;
    }
}
