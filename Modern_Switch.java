import java.util.Scanner;

public class Modern_Switch {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int day=5;
        String result=switch(day){
            case 1->"Monday";
            case 2->"Tuesday";
            case 3->"Wednesday";
            case 4->"Thursday";
            case 5->"Friday";
            case 6->"Saturday";
            default->"Invalid day";
        };
        System.out.println(result);
        //Display a grade description using A, B, C, D.
        char ch='A';
        String result1=switch(ch){
            case 'A'->"A";
            case 'B'->"B";
            case 'C'->"C";
            case 'D'->"D";
            default->"Invalid character";
        };
System.out.println(result1);
//Use String switch to display a programming course description.
String sc1="java";
String result2=switch(sc1){
    case "java"->"Java programming";
    case "python"->"Python programming";
    case "JavaScript"->"Javascript";
    default->"Invalid course";
};
System.out.println(result2);
//Create a calculator using modern switch.
int a=sc.nextInt();
int b=sc.nextInt();
System.out.println("enter ur choice");
int result3=sc.nextInt();
int result4=switch(result3){
    case 1->{
        System.out.println("addition");
        yield a+b;
    }
    case 2->{
        System.out.println("subraction");
        yield a-b;
    }
    case 3->{
        System.out.println("Multiplication");
        yield a*b;
    }
    case 4->{
        if(b==0){
            System.out.println("Not disible by 0");
        }
        yield a/b;
    }

    default->
    {
        System.out.println("INvalid");
        yield 0;
    }
};
System.out.println(result4);
sc.close();
        }
    }

