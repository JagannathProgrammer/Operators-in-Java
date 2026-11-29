

public class LogicalOperators {
    public static void main(String[] args) {
        int age = 20;
        System.out.println("Logical AND (&&): "+ (age>=18 && age<=60));
        System.out.println("Logical OR (||): "+ (age<18 || age>60));
        System.out.println("Logical NOT (!): "+ !(age>=18));
    }
}
