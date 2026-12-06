import java.util.Scanner;

public class Pratice_Forloop {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
       // Print numbers from 1 to 50.
       for(int i=1;i<=50;i++){
        System.out.println(i);
       }
       //Print numbers from 50 to 1.
       for(int i=50;i>0;i--){
        System.out.println(i);
       }
       //Print all even numbers from 1 to 100.
       for(int i=2;i<100;i+=2){
        System.out.println(i);
       }
       //Print all odd numbers from 1 to 100.
       for(int i=1;i<=100;i+=2){
        System.out.println(i);
       }
       //Print multiples of 5 from 5 to 100.
       for(int i=5;i<=100;i+=5){
        System.out.println(i);
       }
       //Print your name 10 times using a for loop.
       for(int i=1;i<=10;i++){
        System.out.println("Navya");
       }
       //Find the sum of numbers from 1 to N using user input.
        System.out.println("enyer number for sum");
        int num=sc.nextInt();
        int sum=0;
        for(int i=1;i<=num;i++){
            sum=sum+i;
        }
        System.out.println(sum);
        //Print the multiplication table of any number.
        int n=5;
        for(int i=1;i<=10;i++){
            System.out.println(n+"*"+i+"="+(n*i));
        }
        //Find the factorial of a number.
        System.out.println("enter number for factorail");
        int num2=sc.nextInt();
        int fact=1;
        for(int i=1;i<=num2;i++){
            fact=fact*i;
        }
        System.out.println(fact);
        //Count how many numbers between 1 and 100 are divisible by 3.
        int count=0;
        for(int i=1;i<=100;i++){
            if(i%3==0){
                count=count+1;
            }
        }
        System.out.println(count);
        //Calculate the sum of even numbers between 1 and 100.
        int sum1=0;
        for(int i=2;i<=100;i+=2){
            sum1=sum1+i;
        }
        System.out.println(sum1);
        //ind the power of a number without using Math.pow().
        System.out.println("enter  umber to find power");
        int number2=sc.nextInt();
         System.out.println("enter   power");
        int power=sc.nextInt();
        int power_number=1;
        for(int i=1;i<=power;i++){
            power_number=power_number*number2;
            
        }
        System.out.println(power_number);
        //Reverse the digits of an integer using a for loop.
        //Check whether a number is prime using a for loop.
        System.out.println("enter number to check wherether primew or not");
        int number3=sc.nextInt();
        boolean isPrime=true;
        if(number3<=1){
            isPrime=false;
        }else{
        for(int i=2;i<=number3;i++){
            if(number3%i==0){
                isPrime=false;
                break;

            }
        }
        }
        if(isPrime){
            System.out.println("prime number");
        }
        else{
            System.out.println("Not a prime number");
        }
        //Print all prime numbers between 1 and 100.
        
        for(int num4=2;num4<100;num4++){
            boolean isboolean=true;
        for(int j=2;j<=num4;j++){
            if(num4%j==0){
                isboolean=false;
                break;
            }
        }
            if(isboolean){
                System.out.println(num4);
            }
        }
        //Check Whether a Number Is a Palindrome
    
    }
    }

