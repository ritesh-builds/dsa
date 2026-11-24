package threading;

public class Demo12 {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            while(true){
                System.out.println("Running..");
            }
        });
        t1.setDaemon(true);
        t1.start();
        return;
    }
}

/*
    Daemon threads --> Background running threads
    Threads --> User threads and Daemon threads
*/