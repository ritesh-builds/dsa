package memory;

public class Student {
    String name;
    int age;
    static String college = "UIET";

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // (instance method)
    public void markAttendence(){
        System.out.println(name+" is present.");
    }

    // Static method
    public static void chanegCollege(String newCollege){
        college = newCollege;
    }
}
