package threading;

public class Demo6 {
    public static void main(String[] args) {

        Thread mainThread = Thread.currentThread();
        // Thread new stage..
        Thread t1 = new Thread(() -> {
            System.out.println("Name of current thread is: "+Thread.currentThread().getName());
            System.out.println("Main thread state: "+mainThread.getState());
            System.out.println("Threat t1 is running..");
        });

        System.out.println(t1.getState());
        // Runnable state..
        t1.start();
        System.out.println(t1.getState());

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Thread t1 state: "+t1.getState());
    }
}


// Thread Lifecycle..