import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Sample {
    @Test
    public void test_assert(){
        System.out.println("Check equal 5-5");
        assertEquals(5,5,"Check whether 5 equal 5?");
        System.out.println("Check equal 6-6");
        assertEquals(6,7, "Check response result is 6");
        System.out.println("Check assertTrue");
        assertTrue(true);
    }
}
