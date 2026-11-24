package threading;

public class Demo8 {
    public static void main(String[] args) {
        System.out.println("Main thread starting..");

        Thread t1 = new Thread(() -> {
            try {
                Thread.sleep(2000);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
            System.out.println("Thread-0 starts");
        });

        t1.start();

        try {
            t1.join(); // let the thread t1 1st complete it's execution.
            t1.join(1000);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Main thread ends..");
    }
}
