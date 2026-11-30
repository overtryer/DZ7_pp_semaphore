
import java.util.concurrent.ThreadLocalRandom;

public class Runner implements Runnable {

    private final MySemaphore semaphore;
    private final int label;
    private final int permits;

    public Runner(MySemaphore semaphore, int label, int permits) {
        this.semaphore = semaphore;
        this.label = label;
        this.permits = permits;
    }

    @Override
    public void run() {
        int r = 0;
        boolean acquired = false;

        System.out.println("thread " + label + " start");

        try {
            semaphore.acquire(permits);
            acquired = true;

            System.out.println("thread " + label + " is working");

            Thread.sleep(1000);

            for (int i = 0; i < 10000; i++) {
                r = ThreadLocalRandom.current().nextInt();
            }

            System.out.println("thread " + label + " has ended work");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

        } finally {
            if (acquired) {
                semaphore.release(permits);
            }
        }

        System.out.println("thread " + label + " end " + r);
    }
}
