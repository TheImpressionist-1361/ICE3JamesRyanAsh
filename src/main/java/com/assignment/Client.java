package com.assignment;


import java.util.ArrayList;
import java.util.Random;

public class Client {
        // Class attributes; set to private.
        private String name;
        private ArrayList<String> jobs;

        // Constructor for Client class, assigns name to the variable and 
        // initialises an array.
        public Client(String name) {
                this.name = name;
                this.jobs = new ArrayList<>();
        }

        // Getter for the client name.
        public String getName() {
                return this.name;
        }

        // Method to add a job to the jobs array.
        public void addJob(String job) {
                jobs.add(job);
        }

        // Method that returns a random job from the jobs array.
        public String doJob() {
                Random random = new Random();
                int randJobNum = random.nextInt(jobs.size());
                return jobs.get(randJobNum);
        }

        // toString method that returns both the client name and a random job.
        @Override
        public String toString() {
                return String.format("%s %s.", this.name, this.doJob());
        }

        
}
