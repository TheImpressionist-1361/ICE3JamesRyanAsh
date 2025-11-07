package com.assignment;


import java.util.Random;

public class Bakery extends Thread {
        // Class attribute; set to private.
        private DeliveryPerson girl;

        // Constructor for the Bakery class; assigns littleGirl to the girl 
        // attribute.
        public Bakery(DeliveryPerson littleGirl) {
                this.girl = littleGirl;
        }

        // Method to override the Thread run() method. After 5 seconds, randomly
        // calls the girl's breadReady() method in a range of 5 seconds.
        @Override
        public void run() {
                Random rand = new Random();
                while (true) {
                        try {
                                Thread.sleep(5000 + rand.nextInt(5) * 1000);
                        } catch (Exception exception) {
                                System.out.println("Exception happened: " + exception.getMessage());
                        }
                        girl.breadReady();
                }
        }

        // Method to override the Thread start() method. Every second, prints 
        // the client's toString(). Checks to see if the bread is ready, and
        // prints the deliverBread() method for each client if ready and resets
        // the breadStatus to false.
        @Override
        public void start() {
                super.start();
                while (true) {
                        try {
                                Thread.sleep(1000);
                        } catch (Exception exception) {
                                System.out.println("Exception happened: " + exception.getMessage());
                        }
                        for (Client client : girl.getClients()) {
                                System.out.println(client);
                        }

                        if (girl.getBreadStatus()) {
                                for (Client client : girl.getClients()) {
                                        System.out.println(girl.deliverBread(client));
                                }
                        }
                        girl.setBreadStatus(false);
                }
        }
}
