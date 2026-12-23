import java.util.Scanner;
public class threee_array {
    public static void main(String args[]){
        /**int[][][] a={
            {
                {10,20},
                {30,40}
            },
            {
                {50,60},
                {70,80}
            }
        };
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a[i].length;j++){
                for(int k=0;k<a[i][j].length;k++){
                    System.out.print(a[i][j][k]+" ");
                }
                System.out.println();
            }
            System.out.println("New block");
        }**/
       Scanner sc=new Scanner(System.in);
       int a[][][]=new int[2][2][2];
       for(int i=0;i<a.length;i++){
            for(int j=0;j<a[i].length;j++){
                for(int k=0;k<a[i][j].length;k++){
                    a[i][j][k]=sc.nextInt();
                }
                System.out.println();
            }
            System.out.println("New block");
        }
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a[i].length;j++){
                for(int k=0;k<a[i][j].length;k++){
                    System.out.print(a[i][j][k]+" ");
                }
                System.out.println();
            }
            System.out.println("New block");
    }
    
}}
