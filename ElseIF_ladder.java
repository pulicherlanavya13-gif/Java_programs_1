import java.util.Scanner;

public class ElseIF_ladder {
   public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    System.out.println("enter marks");
    int marks=sc.nextInt();
    if(marks>90 && marks<100){
        System.out.println("A");
    }
    else if(marks>80 && marks<89){
        System.out.println("B");
    }
    else if(marks>70 && marks<79){
        System.out.println("C");
    }
    else if(marks>60 && marks<69){
        System.out.println("D");
    }
    else if(marks>40 && marks<59){
        System.out.println("E");
    }
    else{
        System.out.println("Failed");
    }
    //Task 2 – Positive, Negative or Zero

   //Take a number and identify whether it is positive, negative, or zero.
   System.out.println("enter number");
   int num=sc.nextInt();
   if(num>0){
    System.out.println("Positive");
   }
   else if(num<0){
    System.out.println("Negative");
   }
   else{
    System.out.println("Zero");
   }
//Take three numbers and print the largest number. Also handle equal numbers.
    int a=sc.nextInt();
    int b=sc.nextInt();
    int c=sc.nextInt();
    if(a>b && a>c){
        System.out.println("a is largest");
    }
    else if(b>a && b>c){
        System.out.println("b is largest");
    }
    else{
        System.out.println("C is largest");
    }
    /**Task 4 – Electricity Bill

Calculate an electricity bill using these sample slabs:
- Units up to 100 → ₹2 per unit
- 101–200 → ₹3 per unit
- 201–300 → ₹5 per unit
- Above 300 → ₹7 per unit
For this practice task, apply the selected rate to all units. */
System.out.println("enter units");      
int units=sc.nextInt();
if(units<100){
    System.out.println("$2 per unit");
}else if(units>200 && units<101){
    System.out.println("$3 per unit");
}else if(units>300 &&units<201){
    System.out.println("$5 per unit");
}else if(units>300){
    System.out.println("$7 per unit");
}else{
    System.out.println("enter correct units");
}
/**Task 5 – Day Category

Take a number from 1 to 7:
- 1–5 → Weekday
- 6–7 → Weekend
- Otherwise → Invalid Day */
int number=sc.nextInt();
if(number==1||number==2||number==3||number==4||number==5){
    System.out.println("Weekday");
}else if(number==6||number==7){
    System.out.println("weekend");
}
else{
    System.out.println("Invalid day");
}



   } 
}
