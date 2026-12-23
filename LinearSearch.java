public class LinearSearch {
    public static void main(String args[]){
        int a[]={10,20,30};
        int key=20;
        int position=-1;
        for(int i=0;i<a.length;i++){
            if(a[i]==key){
                position=i;
                break;
            }
        }
        if(position!=0){
            System.out.println("element found"+position);
        }else{
            System.out.println("NOt found");
        }

    }
}
