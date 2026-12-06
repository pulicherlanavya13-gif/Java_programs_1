import java.util.Scanner;

public class DO_While {
   public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int num1;
    do{
    num1=sc.nextInt();
    
   }while(num1!=0);
    System.out.println("Lop stoppped");
    int i=2;
    do{
        System.out.println(i);
        i=i+2;
    }while(i<=10);
    //Find the sum of numbers from 1 to N.
    int i1=1;
    int sum=0;
    do{
        sum=sum+i1;
        i1++;
    }while(i1<=5);
    System.out.println(sum);
    //count the number of digits in a number.
    int n=1234;
    int count=0;
    do{
        n=n/10;
        count++;

    }while(n!=0);
    System.out.println(count);
    //Find the sum of digits of a number.
    int n1=1234;
    int sum2=0;
    do{
        int digit=n1%10;
        sum2=sum2+digit;
        n1=n1/10;
    }while(n1!=0);
    System.out.println(sum2);
    //Reverse a number.
    int number=121;
    int original=number;
    int rev=0;
    do{
        int digit=number%10;
        rev=rev*10+digit;
        number=number/10;
    }while(number!=0);
    System.out.println(rev);
    if(original==rev){
        System.out.println("palindrome");
    }else{
        System.out.println("Not palindrome");
    }

}
}
