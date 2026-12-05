public class TernaryOPerator {
    public static void main(String args[]){
        //vote by using ternary operator
        int age=19;
        System.out.println((age>=18)?"vote":"No vote"); 
        //even or odd by using ternary
        int num=9;
        String result=(num%2==0)?"even":"odd";
        System.out.println(result);
        //Nested ternary
        int num1=10;
        String result1=(num1>0)?"positive":
           (num1<0)?"Negative":"Zero";
        System.out.println(result1);
        //Tasks
        //Find the smallest of two numbers using ternary.
        int a=10;
        int b=9;
        int res=(a>b)? a:b;
        System.out.println(res);
        //Check whether a student passed or failed.
        int marks=45;
        System.out.println((marks>=35)?"pass":"fail");
        //Check whether a person is eligible for voting.
        int person=19;
        System.out.println((person>18)?"eligible for vote":"not eligible for vote");
        //Find whether a number is positive or negative.
        int number2=-5;
        System.out.println((number2>0)?"positive":(number2<0)?"Negative":"zero");
        //Find the largest of three numbers using nested ternary.
        int a1=89;
        int b1=80;
        int c1=99;
        System.out.println(((a1>b1)&&(b1>c1))?a1:(b1>c1)?b1:c1);


    }
}
