package deadlock;

public class Philosopher implements Runnable {
    private final String name;
    private final Fork leftFork;
    private final Fork rightFork;

    public Philosopher(String name, Fork left, Fork right) {
        this.name = name;
        this.leftFork = left;
        this.rightFork = right;
    }

    private void doAction(String action) throws InterruptedException {
        System.out.println(name + " " + action);
        Thread.sleep(100);
    }

    @Override
    public void run() {
        try {
            while (true) {
                doAction("думает");

                synchronized (leftFork) {
                    doAction("взял " + leftFork);
                    synchronized (rightFork) {
                        doAction("взял " + rightFork + " - ЕСТ");
                        doAction("положил " + rightFork);
                    }
                    doAction("положил " + leftFork);
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Philosopher{" +
                "name='" + name + '\'' +
                ", leftFork=" + leftFork +
                ", rightFork=" + rightFork +
                '}';
    }
}