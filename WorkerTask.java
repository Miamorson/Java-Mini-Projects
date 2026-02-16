
public class WorkerTask implements Runnable {
    public static void main (String[] args) {

        Thread T1 = new Thread(new WorkerTask(), "Worker-1");
        Thread T2 = new Thread(new WorkerTask(), "Worker-2");
        Thread T3 = new Thread(new WorkerTask(), "Worker-3");

        T1.start();
        T2.start();
        T3.start();


    }
    public void run() {

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
            System.out.println(Thread.currentThread().getName() + " is interrupted!");
           
        }
            System.out.println(Thread.currentThread().getName() + " has finished execution!");
            
    }
}
