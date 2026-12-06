public class WhileLoop {
    public static void main(String args[]){
        //Print numbers from 1 to N
        int i=1;
        int n=5;
        while(i<=n){
            System.out.println(i);
            i++;
        }
        //Print numbers from N to 1
        int i1=5;
        while(i1>=0){
            System.out.println(i1);
            i1--;

        }
        //Print even numbers using while loop
        int i2=2;
        while(i2<=10){
            System.out.println(i2);
            i2+=2;
        }
        //10. Find the sum of numbers from 1 to N
        int sum=0;
        int i3=1;
        int num=5;
        while(i3<=num)
        {
            sum=sum+i3;
            i3++;

        }
        System.out.println(sum);
        //count
        int n1=4860;
        int count=0;
        if(n1==0){
            count=1;
        }else{
            while(n1!=0){
                count ++;
                n1=n1/10;
            }
        }
        System.out.println(count);
        //Find the sum of digits using while loop
        int number=1234;
        int divi;
        int sum1=0;
        while(number>0){
            divi=number%10;
            sum1=divi+sum1;
            number=number/10;
        


        }
        System.out.println(sum1);
        //Reverse a number using while loop
        int number2=1234;
        int res=0;
        while(number2>=0){
            int digit=number2%10;
            res=res*10+digit;
            number2=number2/10;
            
        }
        //17. Check whether a number is a palindrome using while loop
        int num3=121;
        int original=num3;
        int rev=0;
        while(num3>0){
            int digit=num3%10;
            rev=rev*10+digit;
            num3=num3/10;
        }
        if(num3==original){
            System.out.println("palindrome");
        }
        else{
            System.out.println("Not palindrome");
        }
    }
}
