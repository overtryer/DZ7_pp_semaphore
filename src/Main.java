
public class Main {

    private static final int threadsNum = 60;
    private static final int maxPermits = 3;

    public static void main(String[] args) throws InterruptedException {

        MySemaphore semaphore = new MySemaphore(maxPermits);

        Thread[] threads = new Thread[threadsNum];

        for (int i = 0; i < threadsNum; i++) {
            int permits = 1;

            threads[i] = new Thread(
                    new Runner(semaphore, i, permits)
            );
        }

        for (int i = 0; i < threadsNum; i++) {
            threads[i].start();
        }

        for (int i = 0; i < threadsNum; i++) {
            threads[i].join();
        }

        System.out.println("all threads finished");
    }
}
