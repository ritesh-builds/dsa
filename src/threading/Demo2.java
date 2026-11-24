package threading;

public class Demo2 {
    public static void main(String[] args) {
        MyRunnable r1 = new MyRunnable();
        Thread t1 = new Thread(r1);
        t1.start();

        Thread t2 = new Thread(() -> System.out.println("Thread 2 is running.."));
        t2.start();
    }
}

class MyRunnable implements Runnable {

    @Override
    public void run() {
        System.out.println("Thread 1 is running..");
    }
    
}
// Creating thread using the runnable interface.