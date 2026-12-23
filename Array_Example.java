import java.util.Scanner;

public class Array_Example {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int marks[]={89,56,45,56,78};
        for(int i=0;i<marks.length;i++){
            System.out.println(marks[i]);
        }
        System.out.println(marks[0]);
        System.out.println(marks[marks.length-1]);
        //Store 10 numbers in an array and calculate their sum.
        int sum=0;
        for(int i=0;i<marks.length;i++){
            sum=sum+marks[i];
        }
        System.out.println(sum);
        //Store 5 student marks and calculate their average.
        int avg=0;
        for(int i=0;i<marks.length;i++){
            avg=sum/5;
        }
        System.out.println(avg);
//Create an array of 10 numbers and count how many are even and odd.
int even_count=0;
int odd_count=0;
int arr[]={12,34,23,45,56,78};
for(int i=0;i<arr.length;i++){
    if(arr[i]%2==0){
        even_count++;
    }else{
        odd_count++;
    }
}
System.out.println(even_count);
System.out.println(odd_count);
//Store the salaries of 10 employees and calculate the total salary and average salary.
int emp[]={12000,40000,500000,30000,20000};
int total=0;
int average=0;
for(int i=0;i<emp.length;i++){
total=total+emp[i];
average=total/5;
}
System.out.println(total);
System.out.println(average);
//Store 20 numbers and find the largest and smallest values.
int num[]={1,2,34,56,23,12,34,2,7};
int min=num[0];
int max=num[0];
for(int i=0;i<num.length;i++){
    if(min>num[i]){
        min=num[i];
    }else if(max<num[i]){
        max=num[i];
    }
    else{
        System.out.println("error");
    }
}
System.out.println(min);
System.out.println(max);
//Create an array using new, assign values, and find the largest element.
int numbers[]=new int[10];
numbers[0]=90;
numbers[1]=70;
numbers[2]=30;
numbers[3]=60;
numbers[4]=50;
int large=numbers[0];
for(int i=0;i<numbers.length;i++){
    if(large<numbers[i]){
        large=numbers[i];
    }
    
}
System.out.println(large);
//Update the second and fourth elements of an array.
numbers[1]=45;
numbers[3]=90;
System.out.println(numbers[1]);
System.out.println(numbers[3]);
//Create an array of 10 numbers using a loop and print the elements in reverse order.
int n1[]={1,2,3,4,5,6,7,8,9};
for(int i=n1.length-1;i>=0;i--){
    System.out.println(n1[i]);
}
//Count how many times a given number occurs in an array.
int count1=0;
for(int i=0;i<numbers.length;i++){
    if(numbers[i]==90){
        count1++;
    }
}System.out.println(count1);
//Print all String elements using enhanced for.
String sr[]={"er","rc","rt","wt"};
for (String sc1:sr){
    System.out.println(sc1);
}
//Read five numbers from the user using Scanner and print them.
System.out.println("enter array elements");
int a[]=sc.nextInt();
    }
}
