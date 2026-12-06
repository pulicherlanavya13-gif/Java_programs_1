public class For_loop {
    public static void main(String args[])
    {
    //Printing numbers in reverse order
    for(int i=10;i>0;i--){
        System.out.println(i);
    } 
    //Printing even numbers
    for(int i=2;i<=10;i+=2){
        System.out.println(i);
    } 
    //Sum of numbers using a for Loop
    int sum=0;
    for(int i=1;i<=5;i++){
        sum=sum+i;
    }
    System.out.println(sum);
    //Multiplication table using a for Loop
    int n=2;
    for(int i=1;i<=10;i++){
        System.out.println(n+"*"+i+"="+n*i);
    }
    //Factorial using a for Loop
    int fact=5;
    int factorial=1;
    for(int i=1;i<=fact;i++){
        factorial=factorial*i;
    }
    System.out.println(factorial);
    //Different ways to write a for Loop
    //1.Normal for loop
    for(int i=0;i<=5;i++){
        System.out.println(i);
    }
    //2.Multiple initialization variables
    for(int i=1,j=5;i<=5;i++,j--){
        System.out.println(i+","+j);
    }
    //3.Omitting initialization
    int i=1;
    for(;i<=5;i++){
        System.out.println(i);
    }
    //4.Omitting update
    for(int i1=1;i<=5;){
        System.out.println(i);
        i1++;
    }
    //5.omitting three parts
    int i1=1;
    for(;;){
        if(i>5){
            System.out.println(i);
            break;
        }
        i1++;
    }
    }

}
