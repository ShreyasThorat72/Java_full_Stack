class Printer {
    void print(String text) {
        System.out.println("String: " + text);
    }

    void print(int number) {
        System.out.println("Integer: " + number);
    }
}

public class compile_time{
    public static void main(String[] args) {
        Printer p = new Printer();
        p.print("Hello"); // Resolved at compile time
        p.print(42);      // Resolved at compile time
    }
}