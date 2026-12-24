class Solution {
    public void rotate(int[][] matrix) {

                

            int t = 0;
            int b = matrix.length-1;

            while(t<b){
                int[] temp = matrix[t];
                matrix[t] = matrix[b];
                matrix[b] = temp;
                t++;
                b--;
            }

        



        for(int i = 0; i < matrix.length-1;i++){
            for(int j = matrix.length-1; j>i;j--){
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;

            }
        }
        System.out.println(matrix); 
    }
}
