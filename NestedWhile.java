public class NestedWhile {
    public static void main(String args[]){
        int i=1;
        while(i<=4){
            int j=1;
            while(j<=4){
                System.out.print("*");
                j++;
            }
            System.out.println();
            i++;
        }
        //Right-Angled Triangle Pattern
        int i1=1;
        while(i1<=5){
            int j1=1;
            while(j1<=i1){
                System.out.print("*");
                j1++;
            }
            System.out.println();
            i1++;
        }
        //Multiplication Tables Using Nested while
        int i2=1;
        while(i2<=5){
            int j2=1;
            while(j2<=10){
                System.out.println(i2+"*"+j2+"="+(i2*j2));
                j2++;
            }
            System.out.println();
            i2++;
            int i4=1;
            while(i4<=5){
                for(int j=1;j<=4;j++){
                    if(j==2){
                        continue;
                    }
                    System.out.print(i+""+j);
                    j++;
                }
                System.out.println();
                i4++;
            }
        }
    }
}
