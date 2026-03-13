package Java8.multithreading;

public class Parent implements Runnable{

    public void method1()
    {
        for(int i = 0;i<5;i++)
        {
            System.out.println("Parent method "+i);
        }
    }

    @Override
    public void run() {
        for(int i = 0;i<5;i++)
        {
            System.out.println("Parent method "+i);
        }
    }
}
