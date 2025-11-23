package livelock;

import java.util.concurrent.CyclicBarrier;

public class DiningPhilosophersWithLivelock {

    public static void main(String[] args) throws InterruptedException {
        Fork forkA = new Fork("Вилка-A");
        Fork forkB = new Fork("Вилка-B");

        // Барьер на 2 потока
        CyclicBarrier barrier = new CyclicBarrier(2);

        Philosopher p1 = new Philosopher("Философ-1", forkA, forkB, barrier);
        Philosopher p2 = new Philosopher("Философ-2", forkB, forkA, barrier);

        Thread t1 = new Thread(p1);
        Thread t2 = new Thread(p2);
        t1.start();
        t2.start();

        Thread.sleep(5000);
        t1.interrupt();
        t2.interrupt();
    }
}
