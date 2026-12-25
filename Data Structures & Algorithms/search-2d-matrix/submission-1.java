class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        
        int row = getPotentialRow(matrix, target);
        if (row > -1) {
            return checkElement(matrix, row, target);
        } else {
            return false;
        }
    }

    public int getPotentialRow(int[][] matrix, int target) {
        int top = 0;
        int down = matrix.length - 1;
        while (top <= down) {
            int mid = top + (down - top) / 2;
            if (matrix[mid][0] <= target && target <= matrix[mid][matrix[0].length - 1]) {
                return mid;
            }
            if (matrix[mid][0] < target) {
                top = mid + 1;
            } else {
                down = mid - 1;
            }
        }

        return -1;
    }

    public boolean checkElement(int[][] matrix, int row, int target) {
        int left = 0;
        int right = matrix[0].length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (matrix[row][mid] == target) {
                return true;
            }
            if (matrix[row][mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return false;
    }
}
