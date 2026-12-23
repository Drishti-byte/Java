/*program to implement priority threads*/
class A extends Thread 
{
    public void run()
    {
        System.out.println("Thread A started");
        for(int i = 1;i <= 5;i++)
        {
            System.out.println("Thread A: i = "+i);
        }
        System.out.println("Exit from A");
    }
}
class B extends Thread 
{
    public void run()
    {
        System.out.println("Thread B started");
        for(int j = 1;j <= 5;j++)
        System.out.println("Thread B: j = "+j);
        System.out.println("Exit from B");
    }
}
class C extends Thread 
{
    public void run()
    {
        System.out.println("Thread C started");
        for(int k = 1;k <= 5;k++)
        System.out.println("Thread C: k = "+k);
        System.out.println("Exit from C");
    }
}
public class thread5 {
    public static void main(String[] args) {
        A a = new A();
        B b = new B();
        C c = new C();
        c.setPriority(Thread.MAX_PRIORITY);
        b.setPriority(a.getPriority() + 1);
        a.setPriority(Thread.MIN_PRIORITY);
        a.start();
        b.start();
        c.start();
    }
}