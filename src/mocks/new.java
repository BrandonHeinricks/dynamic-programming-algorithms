package mocks;

 class New {
    

//Solunción O(N * K) tanto de tiempo como de memoria.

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


    //Solucion con O(n * k) de tiempo y O(k) de memoria
    public int llenarSacoOp(int[] volumenCajas, int volSaco){
        int[][] dp = new int[2][volSaco + 1];
        for (int j=0; j<=volSaco; j++){
            dp[0][j]=0;
        }
        for (int i=0; i<=1; i++){  
            dp[i][0]=0;
        }
        for(int i = 1; i <= volumenCajas.length; i++){
            for(int j = 1; j <= volSaco; j++){
                if(volumenCajas[i-1] > j){ // NO cabe
                    dp[i % 2][j] = dp[(i-1) % 2][j];
                }
                else{ // SI cabe
                    dp[i % 2][j] = Math.max(dp[(i-1) % 2][j] , 1 + dp[i % 2][j - volumenCajas[i-1]]);
                }
            }
        }
        return dp[volumenCajas.length % 2][volSaco];
    }

    

    // 2022  diciembre, Empresa de aceite de oliva con una lista de clientes , T = maximo de aceite en litros q puede vender en el dia, 
    // quiere maximizar  su beneficio


    public int maximoBeneficio(int[] litros, int[] precioLitro, int[] coste, int T){
    
        int[][] maxBeneficio = new int[litros.length + 1][T + 1];
        for (int x = 0; x <= T; x++) {
            maxBeneficio[0][x] = 0;
        }
        for (int i = 0; i <= litros.length; i++) {
            maxBeneficio[i][0] = 0;
        }
        for(int i = 1; i <= litros.length; i++){
            for(int x = 1; x <= T; x++){
                if(litros[i - 1] > x){ // no le podemos vender, pq no cubrimos lo q pide
                   maxBeneficio[i][x] = maxBeneficio[i-1][x]; 
                }
                else{ // SI podemos venderle a este cliente, 
                    maxBeneficio[i][x] = Math.max(maxBeneficio[i-1][x] , (litros[i - 1] * precioLitro[i - 1] - coste[i - 1]) + maxBeneficio[i - 1][x - litros[i - 1]]);
                }
            }
        }
        return maxBeneficio[litros.length][T];
    }





    //conseguir tamaño del mayor subArray ordenado de manera ascendente

    public int longMaxSubArrayOrdenado(int[] array){
        int max_Total = 1;
        int max_End = 1;
        for(int i = 1; i < array.length; i++){
            if(array[i-1] > array[i]){
                max_End = 1;
            }else{
                max_End ++;
            }
            max_Total = Math.max(max_End , max_Total);
        }
        return max_Total;
    }


    //diciembre 2025,tipos de marmol, maximizar beneficio
    public int maxBeneficio (int[] vA, int[] vB, int x){
        int[][] maxbe = new int[2][x + 1];
        for(int i = 0; i <= x; i++){
            maxbe[0][i] = 0;
        }
        
        for (int f = 1; f <= vA.length; f++) {
        int valA = vA[f - 1];
        int valB = vB[f - 1];
        maxbe[f % 2][0] = maxbe[(f - 1) % 2][0] + valB;

            for (int c = 1; c <= x; c++) {
                int sinUsarA = maxbe[(f - 1) % 2][c] + valB;
                int usandoA = maxbe[(f - 1) % 2][c - 1] + valA;
                maxbe[f % 2][c] = Math.max(sinUsarA, usandoA);
            }
        }
        return maxbe[vA.length % 2][x];
    }


    //Solución no optima en memoria
    public int maxBeneficio(int[] vA, int[] vB, int x) {
    int N = vA.length;

    int[][] maxbe = new int[N + 1][x + 1];

    for (int c = 0; c <= x; c++) {
        maxbe[0][c] = 0;
    }
    for (int f = 1; f <= N; f++) {
        maxbe[f][0] = maxbe[f - 1][0] + vB[f - 1];
    }

    for (int f = 1; f <= N; f++) {
        int valA = vA[f - 1];
        int valB = vB[f - 1];

        for (int c = 1; c <= x; c++) {
            int sinUsarA = maxbe[f - 1][c] + valB;
            int usandoA = maxbe[f - 1][c - 1] + valA;
            maxbe[f][c] = Math.max(sinUsarA, usandoA);
        }
    }
    return maxbe[N][x];
}

    // 2024 december
    // min valor de un subArray de negativos , complejidad O(N) en tiempo, O(1) en memoria


    public int minPeriodosNegativos(int[] registros){
        int min_total = 0;
        int min_continuo = 0;
        for(int i = 0; i < registros.length; i++){
            if(registros[i] < 0){ // caso donde es negativo
                min_continuo += registros[i];
            }else{
                min_continuo = 0;
            }
            min_total = Math.min(min_continuo, min_total);
        }
        return min_total;
    }










    /*

⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⣠⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀
⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣾⣿⣿⣿⣿⣿⣿⣿⣷⣄⠀⠀⠀⠀⠀
⠀⠀⠀⠀⠀⣠⣶⣿⣿⣿⣿⣷⣦⠀⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣧⠀⠀⠀⠀
⠀⠀⠀⢠⣾⣿⣿⣿⣿⣿⣿⣿⣿⣇⠀⢿⣿⣿⡿⠛⠋⠉⠉⠉⠉⠉⠁⠀⠀⠀
⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣴⣾⣿⣿⣶⣶⣿⣿⣿⣿⣶⣶⣶⡄⠀⠀
⠀⠀⣼⣿⡿⠛⠋⠉⣀⣨⣽⣿⣿⣿⣿⣿⣿⣿⣟⡛⠛⠛⠛⠿⢿⣿⣿⡇⠀⠀
⠀⠀⠹⠁⠀⣠⣶⣿⣿⣿⠟⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣦⣄⡀⠈⠙⠃⠀⠀
⠀⠀⠀⢠⣿⣿⣿⣿⠋⠁⣠⣾⣿⣿⣿⣿⣿⣿⣿⠻⠿⣿⣿⣿⣿⣶⣄⠀⠀⠀
⠀⠀⠀⢹⣿⣿⡟⠁⢀⣼⣿⣿⡟⠁⣼⣿⣿⣿⣿⣷⣤⡀⠉⠛⢿⣿⣿⡇⠀⠀
⠀⠀⠀⠀⢻⡟⠀⢠⣾⣿⣿⡟⠀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣷⣄⡀⠈⠛⠇⠀⠀
⠀⠀⠀⠀⠀⠀⠀⣾⣿⣿⣿⠀⢰⣿⣿⣿⠟⢿⣿⣿⣿⣿⣿⣿⣿⣦⡀⠀⠀⠀
⠀⠀⠀⠀⠀⠀⠀⠻⣿⣿⡏⠀⣿⣿⣿⣿⠀⣿⣿⣿⣿⡏⠛⢿⣿⣿⠇⠀⠀⠀
⠀⠀⠀⠀⠀⠀⠀⠀⠈⠻⠇⢠⣿⣿⣿⣯⠀⢻⣿⣿⣿⣿⣷⡀⠙⠟⠀⠀⠀⠀
⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠻⢿⣿⣿⠀⠈⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀
⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠁⠀⠘⠛⠋⠉⠁⠀⠀⠀⠀⠀⠀⠀


*/
}
