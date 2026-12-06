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
//Group weekdays and weekends using multiple case labels.
int days=5;
String result5=switch(days){
    case 1,2,3,4,5->"Weekdays";
    case 6,7->"Weekends";
    default->"Invalid day";
};
//Create a traffic signal program: Red, Yellow, Green
String signal="Green";
String result6=switch(signal){
    case "Red"->"stop";
    case "yellow"->"signal coming";
    case "Green"->"GO";
    default->"Invalid";
};
//Create a student result program that returns Pass, Fail, or Invalid Marks.
int marks=60;
String result7=switch(marks>=0 && marks<100?1:0){
case 1->{
if(marks>35){
    yield "pass";
}else{
    yield "Fail";
} 
}
default->"invalid";
};
//Create a shopping bill program using modern switch and yield.
System.out.println("enter amount you prurchased");
int amount=sc.nextInt();
String Total_amount=switch(amount>=0?1:0){
    case 1->{
    double discount;
    if(amount>=5000){
        discount=20;
    }else if(amount>=3000){
        discount=10;
    }else{
        discount=0;
    }
    double discountAmount=amount*discount/100;
    double finalPrice=amount-discountAmount;
    yield "original amount"+amount+"\n Discount"+discount+"\nDiscountAmount"+"\nFinal price"+finalPrice;
}
    default->"Invalid amount";
};
System.out.println(Total_amount);
//Challenging: Student Result – Pass, Fail, or Invalid Marks
System.out.println("enter ur marks");
int marks2=sc.nextInt();
String results=switch(marks2>=0 && marks2<=100?1:0){
    case 1->
    {
        if(marks2>=35){
            yield "pass";
        }else{
            yield "fail";
        }
    }
    default->"Invalid marks";
};
System.out.println(results);
//12. Challenging: Shopping Bill Using Modern Switch and yield
System.out.println("enter ur choice \nLaptop \nmobile \nHeadphones\nkeyboard");
int choice=sc.nextInt();
System.out.println("enter qunatity");
int qunatity=sc.nextInt();
String bill=switch(choice){
    case 1->{
    if(qunatity<=0){
        yield "Invalid";
    }
    int price=50000;
    int total=price*qunatity;
    yield "price"+price+"qunatity"+qunatity+"total"+total;
    }
    case 2->{
    if(qunatity<=0){
        yield "Invalid";
    }
    int price=20000;
    int total=price*qunatity;
    yield "price"+price+"qunatity"+qunatity+"total"+total;
    }
    case 3->{
    if(qunatity<=0){
        yield "Invalid";
    }
    int price=30000;
    int total=price*qunatity;
    yield "price"+price+"qunatity"+qunatity+"total"+total;
    }
    case 4->{
    if(qunatity<=0){
        yield "Invalid";
    }
    int price=50000;
    int total=price*qunatity;
    yield "price"+price+"qunatity"+qunatity+"total"+total;
    }
    default->"Invalid amount";

};
System.out.println(bill);
sc.close();
        }
    }

