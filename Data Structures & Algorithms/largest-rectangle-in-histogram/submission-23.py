class Solution:
    def largestRectangleArea(self, heights: List[int]) -> int:
        maxArea = 0
        stk = []

        for i in range(len(heights)):
            minWidth = i

            while stk and stk[-1][1] > heights[i]:
                w = i - stk[-1][0]
                minWidth = min(minWidth, stk[-1][0])
                maxArea = max(maxArea, w * stk[-1][1])
                stk.pop()

            stk.append([minWidth, heights[i]])

        while stk:
            w = len(heights) - stk[-1][0]
            minWidth = min(minWidth, i)
            maxArea = max(maxArea, w * stk[-1][1])
            stk.pop()

        return maxArea