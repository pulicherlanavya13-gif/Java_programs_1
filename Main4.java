class InstanceofifElse {
    
}
class Dog extends InstanceofifElse{

}
class cat extends InstanceofifElse{

}
class Main4{
    public static void main(String args[]){
       Dog d=new Dog();
       if(d instanceof Dog){
        System.out.println("This is dog object");
       }
       else{
        System.out.println("This is cat object");
       }
       

    }
}
