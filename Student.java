public class Student{
    public static void main(String args[]){
        int marks[]={80,90,75,85,70};
        int total=0;
        for(int i=0;i<marks.length;i++){
            total=total+marks[i];
        }
        double average=total/marks.length;
        System.out.println(total);
        System.out.println(average);
    }
}