/*program to implement sleep method*/
public class thread4 {
    public static class MyThread extends Thread 
    {
        public void run()
        {
            for(int i = 1;i <= 5;i++)
            {
                try 
                {
                    Thread.sleep(500);
                }
                catch(InterruptedException e)
                {
                    System.out.println(e);
                }
                System.out.println(i);
            }
        }
    }
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();
        t1.start();
        t2.start();
    }
}