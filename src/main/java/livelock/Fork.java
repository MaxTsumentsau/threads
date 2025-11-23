package livelock;

public class Fork {
    private final String name;
    private boolean taken = false;

    public Fork(String name) {
        this.name = name;
    }

    public synchronized boolean tryTake() {
        if (!taken) {
            taken = true;
            return true;
        }
        return false;
    }

    public synchronized void putDown() {
        taken = false;
    }

    public String getName() {
        return name;
    }
}
