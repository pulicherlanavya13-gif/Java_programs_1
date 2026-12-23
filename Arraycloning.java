public class Arraycloning {
    public static void main(String args[]){
        int a[]={10,20,30};
        int b[]=a.clone();
        b[0]=90;
        for(int x:a){
            System.out.println(x);
        }
         for(int x:b){
            System.out.println(x);
        }
    } 
}
