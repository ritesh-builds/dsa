package threading;

public class Demo7 {
    public static void main(String[] args) {
        System.out.println("Main thread starts..");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Main thread ends..");
    }
}
