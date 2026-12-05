public class Task{

    int x = 10;

    public void display() {

        int x = 20;

        if (true) {
            int y = 30;
            System.out.println(x);
            System.out.println(y);
        }

        System.out.println(this.x);
    }

    public static void main(String[] args) {

        Task obj = new Task();
        obj.display();
    }
}
