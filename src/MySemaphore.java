public class MySemaphore {
    private final int curMax;
    private int cur;
    private final Object lock = new Object();

    public MySemaphore(int curMax) {
        this.curMax = curMax;
    }

    public void enter() {
        synchronized (lock) {
            while (cur >= curMax) {
                try {
                    lock.wait();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            cur++;
        }
    }

    public void leave() {
        synchronized (lock) {
            if (cur <= 0) {
                throw new IllegalStateException(
                        "Нельзя освободить разрешение"
                );
            }
            cur--;
            lock.notifyAll();
        }
    }
}
