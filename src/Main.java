public class Main {

    public static void main(String[] args) throws InterruptedException {

        MySemaphore semaphore = new MySemaphore(3);

        int threadsNum = 60;
        Thread[] threads = new Thread[threadsNum];

        for (int i = 0; i < threadsNum; i++) {
            threads[i] = new Thread(new Runner(semaphore, i));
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