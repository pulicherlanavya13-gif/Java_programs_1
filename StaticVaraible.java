public class StaticVaraible {
    static  String company="TCS";
    String name;
    int salary;
    public static void main(String args[]){
       StaticVaraible sv=new StaticVaraible();
       sv.name="Navya";
       sv.salary=90000;
       System.out.println(sv.name);
       System.out.println(company);
       


    }
}
