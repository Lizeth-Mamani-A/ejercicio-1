import java.util.Random;
import java.util.Scanner;
public class BuscadorMatriz {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Random rn=new Random();
        int[][] mat=new int[3][3]; int cont=0;
        for(int i=0;i<=2;i++){
            for(int j=0;j<=2;j++){
                mat[i][j]=rn.nextInt(10)+1;
            }
        }System.out.println("ingrese numero a buscar entre 1-10: "); int n=sc.nextInt();
        for(int i=0;i<=2;i++){
            for(int j=0;j<=2;j++){
                if(mat[i][j]==n){
                    System.out.println("Numero encontrado en la fila "+i+" y la columna "+j); cont=cont+1;
                    break;
                }
            }
        }if(cont==0) System.out.println("Numero no encontrado.");
        for(int i=0;i<=2;i++){
            for(int j=0;j<=2;j++){
                System.out.print(mat[i][j]+" ");
            }System.out.println();
        }
    }
}
