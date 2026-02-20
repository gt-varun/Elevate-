/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package in.ac.jyothyit.bchamcrest;

import static org.hamcrest.CoreMatchers.is;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Admin
 */
public class MaximumTest {
    
    public MaximumTest() {
    }

    @Test
    public void testFindMaximum() {
        assertThat(4,is(Maximum.findMaximum(4, 2)));
    }
    
}
