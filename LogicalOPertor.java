public class LogicalOPertor {
    public static void main(String args[]){
        int age=19;
        if(age>=18 && age>=18){
            System.out.println("elible to vote at has age at least 18");
        }
        else{
            System.out.println("Not eligible");
        }
        //Check whether a number is between 10 and 50 using &&.
        int num=49;
        if(num>=10 && num<=50){
            System.out.println("range of 10 and 50");
        }
        else{
            System.out.println("Not range of 10 and 50");
        }
        //Check whether a number is divisible by 3 OR 5 using ||.
        
        //Check whether a person is NOT eligible to vote using !
        if (!(age>=18)){
            System.out.println("not eligible for vote");
        }
        else{
            System.out.println("eligible for vote");
        }
    }
    
}
