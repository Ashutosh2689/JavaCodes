public class OddEvenThreads{

    private static int number = 1;
    private static final Object lock = new Object();

    public static void main(String[] args) {

        Thread oddThread = new Thread(new OddNumber(), "OddThread");
        Thread evenThread = new Thread(new EvenNumber(), "EvenThread");

        oddThread.start();
        evenThread.start();
    }

    public static class OddNumber implements Runnable {

        void printOdd() {

            while (number <= 100) {

                synchronized (lock) {

                    if (number % 2 == 1) {
                        System.out.println(number + " - " + Thread.currentThread().getName());
                        number++;
                        lock.notify();
                    } else {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }

                }
            }
        }

        @Override
        public void run() {
            printOdd();
        }
    }

    public static class EvenNumber implements Runnable {

        void printEven() {

            while (number <= 100) {

                synchronized (lock) {

                    if (number % 2 == 0) {
                        System.out.println(number + " - " + Thread.currentThread().getName());
                        number++;
                        lock.notify();
                    } else {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }

                }
            }
        }

        @Override
        public void run() {
            printEven();
        }
    }
}