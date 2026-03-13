package Java8.multithreading;

public class main {
    public static void main(String[] args) {
        Parent p = new Parent();
        Thread t = new Thread(p);
        t.start();
        for(int i = 0;i<5;i++)
        {
            System.out.println("main method "+i);
        }
    }
}
