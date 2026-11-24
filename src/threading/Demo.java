package threading;

public class Demo {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.start();
    }
}

class MyThread extends Thread {
    @Override 
    public void run(){
        // logic here..
        System.out.println("Thread is Running..");
    }
}

/*
    t1.start() --> JVM asks OS to create a new thread --> Thread gets it's own stack and PC(program counter).
    Thread execute run

*/