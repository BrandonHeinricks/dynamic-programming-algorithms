package mocks;

 class New {
    

//Solunción O(N * K)

    public int llenarSaco(int[] volumenCajas, int volSaco){
        int[][] dp = new int[volumenCajas.length +1][volSaco +1];
        for (int j = 0; j <= volSaco; j++) {
            dp[0][j] = 0;
        }
        for (int i = 0; i <= volumenCajas.length; i++) {
            dp[i][0] = 0;
        }
        for(int i = 1; i <= volumenCajas.length; i++){
            for(int j = 1; j <= volSaco ; j++){
                if(volumenCajas[i-1] > j){ // NO cabe
                    dp[i][j] = dp[i-1][j];
                }
                else{ // SI cabe
                    dp[i][j] = Math.max(dp[i-1][j], 1 + dp[i][j-volumenCajas[i-1]]);
                }
            }
        }
        return dp[volumenCajas.length][volSaco];
    }



    
}
