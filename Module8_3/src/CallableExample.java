import java.util.concurrent.Callable;
import java.util.function.Function;

public class CallableExample {
    static int func() {
        return 7;
    }

    public static void main(String[] args) {
        Callable c = () -> 1 + 8;
        try {
            System.out.println("Magic number is: " + c.call());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
