import java.util.Scanner;
public class GestionNotas {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("ingrese cantidad de alumnos: "); int n=sc.nextInt();
        int[] vec=new int [n]; double prom=0;
        System.out.println("Alumno Nª\tNota");
        for(int i=0;i<=n-1;i++){
            System.out.print("    "+(i+1)+"\t\t"); int nota=sc.nextInt();
            vec[i]=nota; prom+=nota;
        }double pf=prom/n;
        System.out.println("el promedio de la clase es: "+pf);
        if(pf>=90) System.out.println("¡Excelente clase!");
        else if(pf>=70) System.out.println("¡Buen rendimiento!");
        else System.out.println("¡Necesitamos mejorar!");
        sc.close();
    }
}
