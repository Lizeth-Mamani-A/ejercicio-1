public class MatrizPocoDensa {
    public static void main(String[] args) {
        int[][] matriz=new int[3][3];
        for(int i=0;i<=2;i++){
            for(int j=0;j<=2;j++){
                matriz[i][j]=0;
            }
        }
        matriz[0][1]=5;
        matriz[2][2]=9;
        matriz[1][0]=2;
        for(int i=0;i<=2; i++) {         
            for(int j=0;j<=2; j++) {  
                if(matriz[i][j]!=0) {
                    System.out.println("["+i+", "+j+"] = "+matriz[i][j]);
                }
            }
        }
    }
}
