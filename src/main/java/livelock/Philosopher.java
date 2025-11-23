package livelock;

import java.util.concurrent.CyclicBarrier;

public class Philosopher implements Runnable {
    private final String name;
    private final Fork firstFork;
    private final Fork secondFork;
    private final CyclicBarrier barrier;

    public Philosopher(String name, Fork first, Fork second, CyclicBarrier barrier) {
        this.name = name;
        this.firstFork = first;
        this.secondFork = second;
        this.barrier = barrier;
    }

    public String getName() {
        return name;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                if (firstFork.tryTake()) {
                    //barrier.await();
                    System.out.println(name + " взял " + firstFork.getName());

                    if (secondFork.tryTake()) {
                        //100% livelock
                        barrier.await();
                        System.out.println(name + " ЕСТ с " + firstFork.getName() + " и " + secondFork.getName());

                        secondFork.putDown();
                        firstFork.putDown();
                    } else {
                        System.out.println(name + " не получил " + secondFork.getName() + ", отпускает " + firstFork.getName());
                        firstFork.putDown();
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("поток завершён");
        }
    }
}