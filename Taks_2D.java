public class Taks_2D {
    public static void main(String args[]){
        int a[][]={
            {10,20},
            {30,40}
        };
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a[i].length;j++){
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println(a[1][1]);
        //Find the largest and smallest elements in a 2D array.
        int lar=a[0][0];
        int sma=a[0][0];
        for(int i=0;i<a.length;i++){
            for(int j=1;j<a[i].length;j++){
                if(lar<a[i][j]){
                    lar=a[i][j];
                }
            }
        }
        System.out.println(lar);
        
    }
}
