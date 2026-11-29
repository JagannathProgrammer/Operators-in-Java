

public class BitwiseOperators {
    public static void main(String[] args) {
        int a = 5;
        int b = 3;

        // Bitwise AND
        System.out.println("AND: " + (a & b));

        // Bitwise OR
        System.out.println("OR: " + (a | b));

        // Bitwise XOR
        System.out.println("XOR: " + (a ^ b));

        // Bitwise Complement
        System.out.println("Complement: " + (~a));

        // Left Shift
        System.out.println("Left Shift: " + (a << 1));

        // Signed Right Shift
        System.out.println("Right Shift: " + (a >> 1));

        // Unsigned Right Shift
        System.out.println("Unsigned Right Shift: " + (a >>> 1));
    }
}
