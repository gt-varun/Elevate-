/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package in.ac.jyothyit.junit.ttd;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Admin
 */
public class FactorialTest {
    
    public FactorialTest() {
    }

    @Test
    public void testSomeMethod() {
        assertEquals(6,Factorial.findFactorial(3));
                assertEquals(24,Factorial.findFactorial(4));

    }
    
}
