class Solution {
    public int[][] transpose(int[][] matrix) {
        int length = matrix.length;
        int width = matrix[0].length;
        int[][] matrix2 = new int[width][length];
        for(int i = 0; i < length; i ++){
            for(int j = 0; j < width; j++){
                matrix2[j][i] = matrix[i][j];
            }
        }

    return matrix2;
        
    }
}