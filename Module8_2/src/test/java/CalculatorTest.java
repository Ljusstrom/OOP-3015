import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.RuntimeException;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {
    private static Calculator c;

    @BeforeAll
    public static void setupCalculator(){
        c = new Calculator();
    }

    @BeforeEach
    public void setup() {
        c.clear();           // Makes sure that each test run on a fresh calculator
    }

    @Test
    void testClear() {
        assertEquals(0, c.giveResult());
        c.add(2);
        assertEquals(2, c.giveResult());
        c.clear();
        assertEquals(0, c.giveResult());
    }

    @Test
    void testAdd() {
        System.out.println("add");
        c.add(2);
        assertEquals(2, c.giveResult());
        c.add(2);
        assertEquals(4, c.giveResult());
    }

    @Test
    void testSub() {
        fail("Not yet implemented");
    }
    @Test
    void testMul() {
        fail("Not yet implemented");
    }
    @Test
    void testDiv() {
        System.out.println("div");
        c.div(2);
        assertEquals(0, c.giveResult());
        c.add(10);
        c.div(2);
        assertEquals(5, c.giveResult());
    }
    @Test
    public void divByZero() {
        c.add(2);
        assertThrows(InvalidParameterException.class, () -> c.div(0));
    }

    @Test
    void testGetResult() {
        fail("Not yet implemented");
    }
}