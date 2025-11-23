package twoThreadsWithPrinln;

import java.util.concurrent.Semaphore;

public class SemaphoreRunner {
    private static final Semaphore semaphore1 = new Semaphore(1);
    private static final Semaphore semaphore2 = new Semaphore(0);

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(()->{
            while (true) {
                try {
                    semaphore1.acquire();
                    System.out.print("1");
                    semaphore2.release();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        });

        Thread t2 = new Thread(()->{
            while (true) {
                try {
                    semaphore2.acquire();
                    System.out.print("2");
                    semaphore1.release();
                    //System.out.println();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        });

        t1.start();
        t2.start();
        Thread.sleep(5000);
        t1.interrupt();
        t2.interrupt();
    }
}
