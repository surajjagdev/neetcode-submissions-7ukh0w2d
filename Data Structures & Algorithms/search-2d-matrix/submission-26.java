class Solution {
    int getRow(int[][]matrix, int target) {
        int left = 0;
        int right = matrix.length - 1;
        int cols = matrix[0].length;

        while(left <= right) {
            int mid = left + (right - left) / 2;

            if(target > matrix[mid][cols - 1]) {
                left = mid + 1;
            } else if(target < matrix[mid][0]) {
                right = mid - 1;
            } else {
                // our target is in this row, probably
                return mid;
            }
        }

        return -1;
    }

    public boolean searchMatrix(int[][] matrix, int target) {
        // we can find the correct row and then run binary search on that
        int left = 0;
        int right = matrix[0].length - 1;

        int row = getRow(matrix, target);

        System.out.println(row);

        if(row == -1) {
            return false;
        }

        while(left <= right) {
            int mid = left + (right - left) / 2;
            int value = matrix[row][mid];

            if(value == target) {
                return true;
            } else if(value < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return false;
    }
}
