public class MINIProject_control {
    public static void main(String args[]){
        int marks=90;
        if(marks>35){
            System.out.println("Student is passed");
        }
        else{
            System.out.println("Student is failed");
        }
        for(int i=1;i<=5;i++){
            System.out.println(i);
        }
        for(int i1=1;i1<=5;i1++){
            if(i1==4){
                break;
            }
            System.out.println(i1);
        }
    }
}
