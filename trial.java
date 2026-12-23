/*program to implement three threads*/
class ThreadOne extends Thread {
    public void run() {
     for (int i = 1; i <= 5; i++) {
      System.out.println(Thread.currentThread().getName() + ": " + i);
     }
    }
   }
   class ThreadTwo extends Thread {
    public void run() {
     for (int i = 6; i <= 10; i++) {
      System.out.println(Thread.currentThread().getName() + ": " + i);
     }
    }
   }
   class ThreadThree extends Thread {
    public void run() {
     for (int i = 11; i <= 15; i++) {
      System.out.println(Thread.currentThread().getName() + ": " + i);
     }
    }
   }
public class trial {
    public static void main(String[] args) {
        ThreadOne thread1 = new ThreadOne();
        thread1.setName("Thread-1");
        thread1.setPriority(3);
        ThreadTwo thread2 = new ThreadTwo();
        thread2.setName("Thread-2");
        thread2.setPriority(6);
        ThreadThree thread3 = new ThreadThree();
        thread3.setName("Thread-3");
        thread3.setPriority(9);
        thread1.start();
        thread2.start();
        thread3.start();
    }
}