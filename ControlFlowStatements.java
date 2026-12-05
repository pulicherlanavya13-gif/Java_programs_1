import java.util.Scanner;

public class ControlFlowStatements {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
    //if
    //Voting Eligibility
    /**int age=20;
    if(age>18){
        System.out.println("eligible to vote");
    }
    //Positive Number
    System.out.println("enter number");
    int number=sc.nextInt();
    if(number>0){
        System.out.println("positive");
    }
    //– Exam Pass Check
    System.out.println("enter marks");
    int marks=sc.nextInt();
    if(marks>40){
        System.out.println("passed");
    }
    //Divisibility Check
    System.out.println("enter a number");
    int num=sc.nextInt();
    if(num%5==0){
        System.out.println("number is divisible by 5");
    }
    sc.nextLine();
    //Login Validation
    String username=sc.nextLine();
    String password=sc.nextLine();
    if(username.equals("Navya")&&password.equals("Navya")){
        System.out.println("Login successful");
    }
    //Take three subject marks. If all three marks are greater than or equal to 35, print All Subjects Passed.
    int tel=sc.nextInt();
    int eng=sc.nextInt();
    int hin=sc.nextInt();
    if(tel>=35 && eng>=35 && hin>=35){
        System.out.println("All subjects passed");
    }
    //IF-ELSE
    //Voting Eligibility
    int age1=90;
    if(age1>18){
        System.out.println("eligible for vote");
    }
    else{
        System.out.println("Not eligible for vote");
    }
    //Even or Odd
    int number1=90;
    if(number1%2==0){
        System.out.println("even number");
    }else{
        System.out.println("odd number");
    }
    //Pass or Fail
    int marks1=10;
    if(marks1>35){
        System.out.println("passed");
    }else{
        System.out.println("Failed");
    }
    //Positive or Negative
    int number2=sc.nextInt();
    if(number2>0){
        System.out.println("positive");
    }
    else{
        System.out.println("Negative");
    }
    //Largest of Two Numbers
    System.out.println("enter two numbers");
    int a=sc.nextInt();
    int b=sc.nextInt();
    if(a>b){
        System.out.println("a is biggest");
    }else{
        System.out.println("b is smallest");
    }
    //Login Validation
    String username1=sc.nextLine();
    String password1=sc.nextLine();
    if(username1.equals("navya")&&password1.equals("Navya123")){
        System.out.println("login successful");
    }else{
        System.out.println("Failed");
    //Nested-IF
    int marks=78;
    int income=200000;
    if(marks>=75){
        if(income<=200000){
            System.out.println("scholarship approved");
        }
        else{
            System.out.println("Income certificate is required");
        }
    }else{
        System.out.println("Marks criteria not satisfied");
    }**/
    //Else-if Ladder
    int marks2=20;
    if(marks2>90 && marks2<100){
        System.out.println("A");
    }
    else if(marks2>80 && marks2<89){
        System.out.println("B");
    }
    else if(marks2>70 && marks2<79){
        System.out.println("C");
    }
    else if(marks2>60 && marks2<69){
        System.out.println("D");
    }
    else{
        System.out.println("Failed");
    }
}
}
