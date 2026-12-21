class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        // if we flatten the matrix, then its a simple binary search
        int left = 0;
        int right = (matrix.length * matrix[0].length) - 1;

        while(left <= right) {
            int mid = left + (right - left) / 2;

            int row = mid / matrix[0].length;
            int col = mid % matrix[0].length;
            int value = matrix[row][col];
            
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
