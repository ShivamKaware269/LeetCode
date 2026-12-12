class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;

        int[] row_min = new int[m];
        int[] col_max = new int[n];

        // Minimum in the row
        for(int i = 0; i < m; i++) {
            int min_val = Integer.MAX_VALUE;

            for(int  j = 0; j < n; j++) {
                min_val = Math.min(min_val, matrix[i][j]);
            }
            row_min[i] = min_val;
        }

        // Maximum in the column
        for(int j = 0; j < n; j++) {
            int max_val = Integer.MIN_VALUE;

            for(int i = 0; i < m; i++) {
                max_val = Math.max(max_val, matrix[i][j]);
            }
            col_max[j] = max_val;
        }

        ArrayList<Integer> result = new ArrayList<>();
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if((matrix[i][j] == row_min[i]) && (matrix[i][j] == col_max[j])) {
                    result.add(matrix[i][j]);
                }
            }
        }

        return result;
    }
}