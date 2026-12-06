public class NestedForloop {
    public static void main(String args[]){
        for(int i=1;i<=5;i++){
            for(int j=1;j<=2;j++){
                System.out.print("Navya");
            }
            System.out.println();
        }
        //. Right-Angled Triangle Pattern
        for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");

            }
            System.out.println();
        }
        //8. Inverted Right-Angled Triangle
        for(int i=5;i>0;i--){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        //. Number Triangle Pattern
        for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
        // Repeated Number Pattern
        for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++){
                System.out.print(i);

            }
            System.out.println();
        }
        //Print a 5 × 5 star rectangle.
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                System.out.print("*");

            }
            System.out.println();
        }
        //Print an inverted triangle with 5 rows.
        for(int i=5;i>=0;i--){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        //
        for(int i=9;i>=0;i-=2){
            for(int j=1;j<=i;j++)
            {
                System.out.print(" *");
            }
            System.out.println();
        }
           //
           for(int i=1;i<5;i++){
            for(int j=1;j<=3;j++){
                System.out.print(i);

            }
            System.out.println();
           } 
           //
           int num=1;
           for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++)
            {
                System.out.print(num+"");
                num++;
            }
            System.out.println();
           }
           for(int i=1;i<=5;i++){
            for(int j=5;j>=i;j--){
                System.out.print(j);
            }
            System.out.println();
           }
           //Calculate the sum of all numbers from 1 to 5 using nested loops.
           int num1=5;
           int sum=0;
           for(int i=1;i<=num1;i++){
            for(int j=1;j<=i;j++){
                
            }
            sum=sum+i;
            
           }
           System.out.println(sum);
           for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++)
            {
              System.out.print("*");
            }
            System.out.println();
           }
           for(int i=1;i<5;i++){
            for(int j=4;j>=i;j--){
                System.out.print("*");
            }
            System.out.println();
           }
           for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++){
                System.out.print(i);
            }
            System.out.println();
           }
           for(int i=4;i>0;i--){
            for(int j=1;j<=i;j++){
                System.out.print(i);
            }
            System.out.println();
           }
         //pyramid pattern 
         int rows=5;
         for(int i=1;i<=rows;i++){
            for(int j=rows-1;j>=1;j--){
                System.out.print("");
                for(int k=1;k<=i;k++){
                    System.out.print("*");
                }
            }
            System.out.println();

         } 

    }
}
