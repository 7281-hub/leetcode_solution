class Solution {
    public int[][] generateMatrix(int n) {
        int[][] matrix = new int[n][n];
        int top = 0;
        int bottom = n - 1;
        int left = 0;
        int right = n - 1;
        int num = 1;
        int target = n * n;

        while (top <= bottom && left <= right) {
            // 1. Traverse left -> right on top row
            for (int col = left; col <= right && num <= target; col++) {
                matrix[top][col] = num++;
            }
            top++;

            // 2. Traverse top -> bottom on right column
            for (int row = top; row <= bottom && num <= target; row++) {
                matrix[row][right] = num++;
            }
            right--;

            // 3. Traverse right -> left on bottom row
            if (top <= bottom) {
                for (int col = right; col >= left && num <= target; col--) {
                    matrix[bottom][col] = num++;
                }
                bottom--;
            }

            // 4. Traverse bottom -> top on left column
            if (left <= right) {
                for (int row = bottom; row >= top && num <= target; row--) {
                    matrix[row][left] = num++;
                }
                left++;
            }
        }

        return matrix;
    }
}