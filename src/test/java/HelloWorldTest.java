import org.junit.Test;
import static org.junit.Assert.*;
public class HelloWorldTest {
    @Test
    public void testMessage() {
        String msg = "Hii";
        assertEquals("Hello", msg);
    }
}
