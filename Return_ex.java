public class Return_ex {
    static void checkage(int age){
        if(age>=18){
            System.out.println("eligible for age");
            return;
        }
        System.out.println("Not eligible");
    }
    static int add(int a,int b){
        return a+b;
    }
    //Create a method that returns the square of a number.
    static int square(int a){
        return a*a;
    }
    //Create a method that checks whether a number is positive or negative and returns the result as a String
    static void check_number(int num){
        if(num>0&&num!=0){
            System.out.println("Positive");
            return;
        }
        System.out.println("Negative");
    }
    //Create a method that returns the largest of two numbers.
    static int largest_two(int a1,int b1){
        if(a1>b1){
            return a1;
        }
        return b1;
    }
    public static void main(String args[]){
       checkage(18);
       int result=add(10,2);
       System.out.println(result);
       int square_no=square(3);
       System.out.println(square_no);
       check_number(-1);
       int largestTwo=largest_two(5,7);
       System.out.println(largestTwo);
    }
}
