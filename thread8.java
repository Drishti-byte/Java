/*program to implement synchronization*/
class Buying implements Runnable 
{
    int item_avail = 1;
    synchronized public void run()
    {
        System.out.println("Items available: "+item_avail);
        if(item_avail != 0)
        {
            System.out.println("Order placed succesfully");
            try 
            {
                Thread.sleep(1000);
                item_avail = 0;
            }
            catch(InterruptedException e)
            {
                System.out.println(e);
            }
        }
        else 
        System.out.println("Sorry !!! Out of stock");
    }
}
public class thread8 {
    public static void main(String[] args) {
        Buying b = new Buying();
        Thread t1 = new Thread(b);
        Thread t2 = new Thread(b);
        t1.start();
        t2.start();
    }
}