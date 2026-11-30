
public class MySemaphore {

    private final int curMax;
    private int cur = 0;

    private final Object lock = new Object();

    public MySemaphore(int curMax) {
        this.curMax = curMax;
    }

    public void acquire(int n) throws InterruptedException {
        synchronized (lock) {
            while (cur + n > curMax) {
                lock.wait();
            }
            cur += n;
        }
    }

    public void release(int n) {
        synchronized (lock) {
            cur -= n;
            lock.notifyAll();
        }
    }
}
