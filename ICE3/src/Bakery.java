package ICE3JamesRyanAsh.ICE3.src;
import java.util.Random;

public class Bakery extends Thread {
    private LittleGirl girl;

    public Bakery(LittleGirl girl) {
        this.girl = girl;
    }

    @Override
    public void run() {
        Random rand = new Random();
        while (true) {
            try {
                Thread.sleep(1000 + rand.nextInt(9000)); // random 1–10 seconds
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
            girl.breadReady();
        }
    }
}