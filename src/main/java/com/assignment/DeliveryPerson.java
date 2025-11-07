package com.assignment;

import java.util.ArrayList;

public class DeliveryPerson {
        // Class attributes; set to private.
        private ArrayList<Client> clients;
        private boolean breadStatus;

        // Constructor that creates a new array for clients and sets breadStatus
        // to false.
        public DeliveryPerson() {
                this.clients = new ArrayList<>();
                this.breadStatus = false;
        }

        // Getter for the clients array
        public ArrayList<Client> getClients() {
                return clients;
        }

        // Getter for the bread status
        public boolean getBreadStatus() {
                return this.breadStatus;
        }

        // Setter for the bread status
        public void setBreadStatus(boolean breadStatus) {
                this.breadStatus = breadStatus;
        }

        // Method to register new clients and add them to the clients array
        public void registerClient(Client client) {
                this.clients.add(client);
        }

        // Method to remove clients from the array.
        public void removeClient(Client client) {
                this.clients.remove(client);
        }

        // Method to set the bread status to true.
        public void breadReady() {
                setBreadStatus(true);
        }

        // Method that returns a string logging the delivery of bread.
        public String deliverBread(Client client) {
                return String.format("******* delivered bread to %s", client.getName());
        }
}
