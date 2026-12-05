import java.util.Scanner;

public class Switch_ex {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int day=5;
        switch(day){
            case 1:
                System.out.println("MOnday");
                break;
              case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("wednesday");
                break;
              case 4:
                System.out.println("thursday");
                break;
              case 5:
                System.out.println("friday");
                break;
              case 6:
                System.out.println("Saturday");
                break;
            default:
                System.out.println("enter a valid day");
        }
        //Write a program to check vowels using char and switch.
        char character='B';
        switch(character){
            case 'A':
                System.out.println('A');
                break;
            case 'B':
                System.out.println("B");
                break;
            case 'C':
                System.out.println("c");
                break;
            case 'D':
                System.out.println("D");
                break;
            default:
                System.out.println("enter a valid character");

        }
        //Write a program to check vowels using char and switch.
        char chara='A';
        switch(chara){
            case 'A':
                System.out.println("vowels");
                break;
            case 'E':
                System.out.println("vowels");
                break;
            case 'I':
                System.out.println("vowels");
                break;
            case 'O':
                System.out.println("vowels");
                break;
            case 'U':
                System.out.println("vowels");
                break;
            default:
                System.out.println("consonants");
        }
        //Write a program to display a course name using a String switch.
        String course="Java";
        switch(course){
            case "Java":
                System.out.println("Java course");
                break;
            case "python":
                System.out.println("python course");
                break;
            case "javascript":
                System.out.println("javascript courses");
                break;
            default:
                System.out.println("enter crt course name");
        }
        //Create a menu-driven calculator using switch.
        int a=10;
        int b=20;
        System.out.println("1.Addition");
        System.out.println("2.Subraction");
        System.out.println("3.Multiplication");
        System.out.println("4.Division");
        System.out.println("enter ur choice");
        int choice=sc.nextInt();
        switch(choice){
            case 1:
                System.out.println(a+b);
                break;
            case 2:
                System.out.println(a-b);
                break;
            case 3:
                System.out.println(a*b);
                break;
            case 4:
                System.out.println(a/b);
                break;
            default:
                System.out.println("enter a valid choice");

        }
        //Create a restaurant menu with four food choices and display the selected food and price.
        String food="Dosa";
        switch(food){
            case "Dosa":
                System.out.println("price:50");
                break;
            case "puri":
                System.out.println("price:20");
                break;
            case "idly":
                System.out.println("price:10");
                break;
            default:
                System.out.println("enter a valid tiffin");
        }
        //Check whether a number represents a weekday or weekend.
        int day1=4;
        switch(day1){
            case 1:
            case 2:
            case 3:
            case 4:
                System.out.println("Weekday");
                break;
            case 5:
            case 6:
                System.out.println("Weekend");
                break;
            default:
                System.out.println("enter a valid day");
        }
        //Create a simple banking menu: Check Balance, Deposit, Withdraw.
        String cb ="check_balance";
        switch(cb){
            case "check_balance":System.out.println("Your balance is 500");
            break;
            case "Deposit":System.out.println("how much money you want to deposit");
            break;
            case "Withdraw":System.out.println("Withdraw");
            break;
        }
        //Create a mini ATM program using switch and if-else.
         int account_ammount=5000;
         int deposit_amount;
        
        String trasc=sc.nextLine().trim();
        switch(trasc){
            case "checkBalance": if(account_ammount!=0){
                System.out.println(account_ammount);
            }else{
                System.out.println("Your accound has zero ammount");
            }
            break;
            case "Deposit":
            deposit_amount=sc.nextInt();    
            if(deposit_amount>0){ 
                account_ammount=deposit_amount+account_ammount;
                System.out.println("you deposited"+deposit_amount+"balance is"+account_ammount);
            }
            case "Withdraw":if(account_ammount!=0){
                System.out.println("Enter how much you want to withdraw:");
        int with_draw = sc.nextInt();
        sc.nextLine(); // consume leftover newline if reading lines next
        if (with_draw <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
        } else if (with_draw > account_ammount) {
            System.out.println("Insufficient balance.");
        } else {
            account_ammount -= with_draw;
            System.out.println("Remaining balance: " + account_ammount);
        }
        break;
        }
        default:System.out.println("Invalid transaction");
        break;

    }
    }
}
