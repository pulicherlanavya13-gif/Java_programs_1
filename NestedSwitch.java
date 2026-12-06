import java.util.Scanner;

public class NestedSwitch {
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    //Create a nested switch for selecting a college and department.
    System.out.println("enter ur college");
    int college=sc.nextInt();
    System.out.println("enter ur department");
    int department=sc.nextInt();
    switch(college){
        case 1:
        System.out.println("ENgineerring college");
        switch(department){
            case 1:System.out.println("CSE");
            break;
            case 2:System.out.println("DS");
            break;
            case 3:System.out.println("AI");
            break;
            default:
                System.out.println("Invalid Department");
            break;
        };
        break;
        case 2:
            System.out.println("Degree college");
            switch(department){
                case 1:System.out.println("nuero");
                break;
                default:
                    System.out.println("Invalid");
                break;
            };
            break;

    }
    //Create a nested switch for selecting a country and state.
    System.out.println("enter ur country");
    int country=sc.nextInt();
    System.out.println("enter ur state");
    int state=sc.nextInt();
    switch(country){
        case 1:
            System.out.println("india");
            switch(state){
                case 1:
                    System.out.println("AP");
                    break;
                case 2:
                    System.out.println("Kerala");
                    break;
                case 3:
                    System.out.println("UP");
                    break;
                default:
                    System.out.println("Invalid state");
            }
            break;
        case 2:
            System.out.println("USA");
            break;
        default:
            System.out.println("Invalid country");
            break;
    }
    //Create a nested switch for selecting a vehicle type and vehicle model.
    System.out.println("enter vehicle type");
    String vehicletype=sc.nextLine();
    sc.nextLine();
    System.out.println("enter vehicle model");
    String model=sc.nextLine();
    switch(vehicletype){
        case "car":
        System.out.println("car");
        switch(model){
            case "maruti":
                System.out.println("maruti suzuki price around 500000");
                break;
            case "Hyundai":
                System.out.println("Hyndai price around 600000");
                break;
            default:
                System.out.println("Invalid models");
                break;
        }
        break;
       
        case "bike":
            System.out.println("bike");
            switch(model){
                case "Bullet":
                    System.out.println("Bullet");
                    break;
                case "scooty":
                    System.out.println("scooty");
                    break;
                default:
                    System.out.println("Invalid");
                
            
            }
            break;
        default:
            System.out.println("Invalid vehicle type");
    }
    //Create a restaurant menu:
//- Main switch: Vegetarian / Non-vegetarian.
//- Inner switch: Select food.
System.out.println("Enter ur choice\nVegetarian\nNon-vegetarian");
int choice=sc.nextInt();
sc.nextLine();
System.out.println("enter ur food");
String food=sc.nextLine();
switch(choice){
    case 1:
        System.out.println("vegetarian");
        switch(food){
            case "Dosa":
                System.out.println("Dosa");
                break;
            case "Idly":
                System.out.println("idly");
                break;
            default:
                System.out.println("Invalid food");
        }
        break;
    case 2:
        System.out.println("Non vegetarian");
        switch(food){
            case "Biryani":
                System.out.println("biryani");
                break;
            default:
                System.out.println("invalid food");  
        }
        break;
    default:
        System.out.println("invalid food");
}
//Create an online shopping menu with category, product, and price.
System.out.println("enter category clothing/electrical");
String category=sc.nextLine();
System.out.println("enter ur product");
String product=sc.nextLine();
switch(category){
    case "Clothing":
       System.out.println("clothing");
        switch(product){
            case "dress":
                System.out.println("dress price around 2000");
                break;
            case "pant":
                System.out.println("pant price around 500");
                break;
            default:
                System.out.println("invalid");
            
        }
        break;
        case "electrical":
            System.out.println("electrical");
            switch(product){
                case "phone":
                    System.out.println("Phone price around 30000");
                    break;
                case "buds":
                    System.out.println("buds price around 1000");
                    break;
                default:
                    System.out.println("Invalid product");
            }
            break;
            default:
                System.out.println("Invalid category");

}
//Create an ATM program with nested switch:
//- Main menu: Banking / Mini Statement.
//- Banking submenu: Deposit / Withdraw / Balance.
System.out.println("enter amount");
int amount=sc.nextInt();
System.out.println("enter ur choice banking/postoffice");
int choice1=sc.nextInt();
sc.nextLine();
switch(choice1){
case 1:
    System.out.println("Banking");
    System.out.println("enter ur choice 1.Deposit 2.withdraw 3.Balance");
    int choice3=sc.nextInt();
    switch(choice3){
        case 1:{
            if(amount>0){
            System.out.println("Deposit");
            System.out.println("enter how much you want to deposit");
            int deposit=sc.nextInt();
            if(deposit>0){
            amount=amount+deposit;
            System.out.println(amount);
           }   }}
           break;
           case 2:{
            if(amount>0){
                System.out.println("how much you want to withdreaw");
                int withdraw=sc.nextInt();
                if(withdraw>0){
                    amount=amount-withdraw;
                }
                System.out.println(amount);

            }
           
           }
           break;
           case 3:
            if(amount>0){
                System.out.println(amount);
            }
            break;

        }
        break;
        default:
            System.out.println("INvalid amount");
    }
   
}
  }


