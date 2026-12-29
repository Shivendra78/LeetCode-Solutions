class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n=matrix.length;
        int [] prev=new int[n];

        for(int j=0;j<n;j++){
            prev[j]=matrix[0][j];
        }

        for(int i=1;i<n;i++){
            int [] curr =new int[n];

            for(int j=0;j<n;j++){
                int up=prev[j];

                int upLeft=Integer.MAX_VALUE;

                if(j>0) upLeft=prev[j-1];

                int upRight=Integer.MAX_VALUE;

                if(j<n-1) upRight=prev[j+1];

                curr[j]=matrix[i][j] +Math.min(up,Math.min(upLeft,upRight));
            }
            prev=curr;
        }

        int ans=Integer.MAX_VALUE;
        for(int j=0;j<n;j++){
            ans=Math.min(ans,prev[j]);
        }
        return ans;
    }
}