package DeadLock;

public class Deadlock_FIx {


        static Object lock1 = new Object();
        static Object lock2 = new Object();

        public static void main(String[] args) {

            Thread t1 = new Thread(() -> {
                synchronized (lock1) {
                    System.out.println("Thread 1 lock1");

                    try {
                        Thread.sleep(100);
                    } catch (Exception e) {}

                    synchronized (lock2) {
                        System.out.println("Thread 1 lock2 ");
                    }
                }
            });

            Thread t2 = new Thread(() -> {
                synchronized (lock2) {
                    System.out.println("Thread 2 lock2 ");

                    try {
                        Thread.sleep(100);
                    } catch (Exception e) {}

                    synchronized (lock1) {
                        System.out.println("Thread 2 lock1 ni oldi");
                    }
                }
            });

            t1.start();
            t2.start();
        }
    }

