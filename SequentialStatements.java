import java.util.Scanner;

public class SequentialStatements {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Navya");
        System.out.println("19");
        System.out.println("Mother theresa");
        System.out.println("CSD");
        //Arithmetic Operations
        int a=10;
        int b=9;
        System.out.println(a+b);
        System.out.println(a-b);
        System.out.println(a*b);
        System.out.println(a/b);
        //Student Total Marks
        int telugu=70;
        int english=90;
        int hindi=89;
        int science=78;
        int maths=90;
        int social=78;
        int total_marks=telugu+english+hindi+science+maths+social;
        System.out.println(total_marks);
        //Simple Interest
        int p=10000;
        int t=2;
        int r=3;
        double SI=(p*t*r)/100;
        System.out.println(SI);
        System.out.println("enter price of three products");
        int price1=sc.nextInt();
        int price2=sc.nextInt();
        int price3=sc.nextInt();
        System.out.println("enter quantiyty");
        int qunatity1=sc.nextInt();
        int qunatity2=sc.nextInt();
        int qunatity3=sc.nextInt();
        int total_price=(price1*qunatity1)+(price2*qunatity2)+(price3*qunatity3);
        System.out.println(total_price);

    }
}
