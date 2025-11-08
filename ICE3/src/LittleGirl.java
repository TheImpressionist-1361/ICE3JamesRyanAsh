package ICE3JamesRyanAsh.ICE3.src;
public class LittleGirl {
    
    private Client[] clients;
    private int index = 0;

    public LittleGirl(Client[] clients) {
        this.clients = clients;
    }

    public synchronized void breadReady() {
        Client client = clients[index];
        client.breadReady();
        // Return to first client when it goes to the end of array
        index = (index + 1) % clients.length;
    }

}
