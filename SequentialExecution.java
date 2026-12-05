public class SequentialExecution{
    public static void main(String args[]){
        System.out.println("MY Name is Navya");
        System.out.println("I am Learning Java");
        System.out.println("I want to Become a Software Developer");
        //Condition Checking
        int age=21;
        if(age>=18){
            System.out.println("age is greater than 18");
        }
        else{
            System.out.println("age is not greater than 18");
        }
        //Multiple Conditions
        int marks=75;
        if(marks>90){
            System.out.println("Excellent");
        }
        else if(marks>60){
            System.out.println("Good");
        }
        else{
            System.out.println("Nedd Improvement");
        }
        //Looping
        for(int i=1;i<=20;i++){
            System.out.println(i);
        }
        //Jumping statemnets
        for(int i=1;i<=10;i++){
            if(i==5){
                continue;
            }if(i==8){
                break;
            }
            System.out.println(i);
        }
    }
}