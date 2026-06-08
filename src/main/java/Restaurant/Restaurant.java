package Restaurant;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;


public class Restaurant {

    private Lock lock = new ReentrantLock();

    private Condition condition = lock.newCondition();

    private  String idish;


    public  void  product(String cook){

        try {
            lock.lock();

            while (idish != null){
                condition.await();
            }

            idish =cook;

            System.out.println("Ovqat pishdi");
            condition.signalAll();


        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            lock.unlock();
        }
    }


    public  void  consumer(){
        try {
            lock.lock();
            while (idish ==null){
                condition.await();
            }
            System.out.println("ovqat olib ketildi");
            idish =null;
            condition.signalAll();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            lock.unlock();
        }
    }

}

