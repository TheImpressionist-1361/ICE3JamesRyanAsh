package ICE3JamesRyanAsh.ICE3.src;
public class Client {
    
    private String name;
    private String[] actions = {
        "cleaning the barn",
        "walking the animals",
        "churning butter",
        "washing his truck",
        "line dancing"
    };

    public Client(String name) {
        this.name = name;
    }

    public void doSomething() {
        int index = (int) (Math.random() * actions.length);
        System.out.println(name + " " + actions[index] + ".");
    }

    public void breadReady() {
        System.out.println("******* delivered bread to " + name);
    }
    
}
