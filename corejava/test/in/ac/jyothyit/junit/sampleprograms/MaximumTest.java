
package in.ac.jyothyit.junit.sampleprograms;

import org.junit.Test;
import static org.junit.Assert.*;


public class MaximumTest {
    
    public MaximumTest() {
    }

    @Test
    public void testSomeMethod() {
        assertEquals(10,Maximum.findMaximum(10, 04));
        assertEquals(10,Maximum.findMaximum(4, 10));
        assertEquals(-2,Maximum.findMaximum(-2, -8));

    }
    
}
