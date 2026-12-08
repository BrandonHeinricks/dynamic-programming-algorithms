package excercices;

public class basics {
    
    /*
    Imagina que tienes una escalera de meta peldaños (por ejemplo, meta = 5).
    Te dan un array saltos con los tipos de zancada que puedes dar (por ejemplo, saltos = [1, 2, 5], 
    puedes subir de 1 en 1, de 2 en 2, o de 5 en 5, y puedes repetir cada tipo de salto las veces que quieras).

    Objetivo: Calcular de cuántas formas distintas puedes llegar exactamente al peldaño meta usando los tipos 
    de salto disponibles. (Nota: el orden no importa, subir 1 + 2 es la misma combinación que 2 + 1).
    */

    public int numManeras(int meta, int[] saltos){
        int dp[][] = new int [saltos.length + 1][meta + 1];
        for(int c = 0; c < meta + 1; c++){
            dp[0][c] = 0;
        }
        for(int f = 0; f < saltos.length + 1 ; f++){
            dp[f][0] = 1;
        }
        for(int i = 1; i < dp.length; i++){
            for(int p = 1; p < dp[0].length; p++){
                if(p < saltos[i-1]){ // no cabe
                    dp[i][p] = dp[i-1][p];
                }
                else if(p >= saltos[i-1]){ // Si cabe
                    dp[i][p] = dp[i-1][p] + dp[i][p-saltos[i-1]];
                }
            }
        }
        //La matriz tiene saltos.length + 1 filas, por lo que el último índice válido de fila es saltos.length

        return dp[saltos.length][meta];   
    }




    //Problema de la mochila sin guardar el tipo de objetos guardados, solo el valor.
    public int mochilaDp(int k, int[] valor, int[] peso){
        int[][] dp = new int[valor.length +1][k + 1];
        for(int j = 0; j < k + 1 ; j++){
            dp[0][j] = 0;
        }
        for(int i = 0; i < valor.length; i++){
            dp[i][0] = 0; 
        }
        for( int f = 1; f <= valor.length +1; f++){
            for(int c = 1; c <= k ; c++){
                if(peso[f - 1] > c){ // NO cabe
                    dp[f][c] = dp[f-1][c];
                }
                else{ // SI cabe
                    dp[f][c] = Math.max(dp[f-1][c], valor[f-1] + dp[f - 1][c - peso[f - 1]]);
                }
            }
        }
        return dp[valor.length][k];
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