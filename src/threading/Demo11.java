package threading;

public class Demo11 {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            System.out.println("Custom thread t1 is running..");
        });

        Thread t2 = new Thread(() -> {
            System.out.println("Custom thread t2 is running..");
        });
        t1.start();
        t2.start();
        t1.setPriority(10);
        System.out.println(t1.getPriority());   
    }
}


/*
    Thread Priority..
    MAX_PRIORITY = 10
    MIN_PRIORITY = 1
    NORM_PRIORITY = 5  

    Depends on OS
        may respect the priority 
        partially respect
        may not respect
*/