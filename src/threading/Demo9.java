package threading;

public class Demo9 {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                System.out.println("T1: "+i);
                Thread.yield();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                System.out.println("T2: "+i);
            }
        });

        t1.start();
        t2.start();
    }
}

// Thread.yield() --> I'm willing to give my cpu time to someone else with same or higher priority.
// this is only a request to the OS this is not always true..