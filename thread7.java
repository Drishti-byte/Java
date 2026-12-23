/*program to implement join() method*/
public class thread7 extends Thread{
    public void run()
    {
        for(int i = 3;i > 0;i--)
        {
            try 
            {
                Thread.sleep(1000);
            }
            catch(InterruptedException e)
            {
                System.out.println(e);
            }
            System.out.println(i);
        }
    }
    public static void main(String[] args) {
        thread7 t1 = new thread7();
        thread7 t2 = new thread7();
        thread7 t3 = new thread7();
        t1.start();
        try 
        {
            t1.join();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
        t2.start();
        t3.start();
    }
}