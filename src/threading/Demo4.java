package threading;

public class Demo4 {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            System.out.println("Name of my current thread is: "+Thread.currentThread().getName());
        });

        // t1.start();
        t1.run();
    }
}
