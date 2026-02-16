


public class MyRunnable implements Runnable {
   
    @Override
    public void run() {

        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        } 
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }

    public static void main (String[] args) {

        MyRunnable myRunnable = new MyRunnable();
        Thread thread1 = new Thread(myRunnable);

        System.out.println("Game will start in...");

        thread1.start();

        try {
             thread1.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
       

        System.out.println("Game over.");

        
    }
}
