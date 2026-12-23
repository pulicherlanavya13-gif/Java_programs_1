import java.util.Scanner;
public class Two_Darray {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int[][] num={
            {10,20},
            {30,40},
            {50,60}
        };
        int sum=0;
        for(int i=0;i<num.length;i++){
            for(int j=0;j<num[i].length;j++){
                sum=sum+num[i][j];
                //System.out.print(num[i][j]+" " );
            }
            //System.out.println();
        }
        System.out.println(sum);
        int a[][]=new int[2][3];
        System.out.println("enter 6 numbers fro an array");
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a[i].length;j++){
                a[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a[i].length;j++){
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
    }
}
