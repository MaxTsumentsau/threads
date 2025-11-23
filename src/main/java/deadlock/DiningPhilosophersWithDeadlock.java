package deadlock;

public class DiningPhilosophersWithDeadlock {
    public static void main(String[] args) {
        int philosophersCount = 5;
        Fork[] forks = new Fork[philosophersCount];
        for (int i = 0; i < forks.length; i++) {
            forks[i] = new Fork(i + 1);
        }

        Philosopher[] philosophers = new Philosopher[philosophersCount];
        Thread[] threads = new Thread[philosophersCount];

        for (int i = 0; i < philosophers.length; i++) {
            Fork leftFork = forks[i];
            System.out.println("Подана левая вилка: "+ leftFork.toString());
            Fork rightFork = forks[(i + 1) % forks.length]; //следующая по кругу
            System.out.println("Подана правая вилка: "+ rightFork.toString());

            //создание дедлока
            philosophers[i] = new Philosopher("Философ-" + (i + 1), leftFork, rightFork);
            System.out.println(philosophers[i]);
            threads[i] = new Thread(philosophers[i]);
        }

        for (Thread thread : threads) {
            thread.start();
        }

        //проверка на дедлок
        try {
            Thread.sleep(3000);

            boolean allAlive = true;
            for (Thread thread: threads) {
                if (!thread.isAlive()) {
                    allAlive = false;
                    break;
                }
            }

            if (allAlive) {
                for (Thread thread : threads) {
                    System.out.println(thread.getName()+ " состояние: " +thread.getState());
                }
            }

        } catch (InterruptedException e) {
            System.out.println("Произошла ошибка: "+ e.getMessage());
        }
    }
}
