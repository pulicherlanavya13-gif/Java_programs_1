public class Continue_ex {
    public static void main(String args[]){
        for(int i=1;i<=10;i++){
            if(i%2==0){
                continue;

            }
            System.out.println(i);
        }
        //Print numbers from 1 to 20, skipping multiples of 3.
        for(int i=1;i<=20;i++){
            if(i%3==0){
                continue;
            }
            System.out.println(i);
        }
        //Print numbers from 1 to 50, skipping even numbers.
        for(int i=1;i<=50;i++){
            if(i%2==0){
                continue;
            }
            System.out.println(i);
        }
        //Print all numbers from an array except negative numbers.
        int arr[]={1,-2,3,4,-2};
        for(int num:arr){
            if(num<0){
                continue;
            }
            System.out.println(num);
        }
    }
}
