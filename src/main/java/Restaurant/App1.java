package Restaurant;

import Restaurant.Restaurant;

public class App1 {
    public static void main(String[] args) {

        Restaurant restaurant = new Restaurant();

        String[]array={"Shorva,Osh,Manti,Dimlama"};

        for (int i = 0; i < array.length; i++) {
            final int index= 1; //*
            new Thread(()->{

                restaurant.product(array[index]);

            }).start();
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        for (int i = 0; i < 4; i++) {
            new  Thread(()-> {

                restaurant.consumer();

            }).start();
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }


    }
}
