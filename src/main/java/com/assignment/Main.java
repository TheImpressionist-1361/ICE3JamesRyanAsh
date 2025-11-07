package com.assignment;


import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Initialising clients.
        Client c1 = new Client("Peter");
        Client c2 = new Client("Paula");

        // Initialising little girl through the DeliveryPerson object.
        DeliveryPerson girl = new DeliveryPerson();

        // Initialising bakery
        Bakery bakery = new Bakery(girl);

        // Creating jobs for the clients.
        String j1 = "cleaning the barn";
        String j2 = "walking the animals";
        String j3 = "churning butter";
        String j4 = "washing his truck";
        String j5 = String.format("and %s line dancing", c1.getName());

        // Adding respective jobs to each client.
        c1.addJob(j4);
        c2.addJob(j5);

        // Creating an array of the clients.
        ArrayList<Client> clients = new ArrayList<>();
        clients.add(c1);
        clients.add(c2);
        
        // Iterating through each client in the clients array to add more jobs 
        // and register them to the girl.
        for (Client client : clients) {
            client.addJob(j1);
            client.addJob(j2);
            client.addJob(j3);

            girl.registerClient(client);
        }
        
        // Calling the bakery's start() method.
        bakery.start();
    }


}