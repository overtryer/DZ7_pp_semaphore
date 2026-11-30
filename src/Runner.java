import java.util.concurrent.ThreadLocalRandom;

public class Runner implements Runnable{
    private MySemaphore semaphore;
    private int label;

    public Runner(MySemaphore semaphore, int label) {
        this.semaphore = semaphore;
        this.label = label;
    }

    @Override
    public void run() {
        int r = 0;
        boolean acquired = false;

        System.out.println("thread " + label +  " start");

        try {
            semaphore.enter();
            acquired = true;

            System.out.println("thread " + label + " is working");

            Thread.sleep(1000);

            for (int i = 0; i < 10000; i++) {
                r = ThreadLocalRandom.current().nextInt();
            }

            System.out.println("thread " + label + " has ended work");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            if (acquired) semaphore.leave();
        }

        System.out.println("thread " + label + " end " + r);
    }
}
