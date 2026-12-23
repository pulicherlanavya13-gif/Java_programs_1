public class Break_pro {
   public static void main(String args[]){
    //Print numbers from 1 to 20, but stop when the number reaches 12.
    for(int i=1;i<=20;i++){
        if(i==12){
            break;
        }
        System.out.println(i);
    }
    //Search for number 30 in an array and stop when it is found.
    int num[]={1,2,3,4,4,30,2};
    for(int number:num){
        if(number==30){
            continue;
        }
        System.out.println(number);
    }
   } 
}
