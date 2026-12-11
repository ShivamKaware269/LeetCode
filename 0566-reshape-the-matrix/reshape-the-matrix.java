class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {
         
        int m = mat.length;
        int n = mat[0].length;

        // Case 1 
        if((m*n) != (r*c)) {
            return mat;
        }

        // Case 2
        if((r==m) && (c==n)) {
            return mat;
        }

        // Case 3
        int new_i = 0;
        int old_i = 0;
        int new_mat[][] = new int[r][c];

        while((new_i < r*c) &&(old_i < m*n)) {

            // Pattern
            new_mat[new_i/c][new_i%c] = mat[old_i/n][old_i%n];

            new_i++;
            old_i++;
        }
        return new_mat;
    }
}