package ICE3JamesRyanAsh.ICE3.src;
public class App {
    public static void main(String[] args) {
        Client peter = new Client("Peter");
        Client paula = new Client("Paula");

        Client[] clients = { peter, paula };

        LittleGirl littleGirl = new LittleGirl(clients);
        Bakery bakery = new Bakery(littleGirl);

        bakery.start();

        while (true) {
            for (Client c : clients) {
                c.doSomething();
                try {
                    Thread.sleep(2000);
                } catch (Exception e) {}
            }
        }
    }
}
