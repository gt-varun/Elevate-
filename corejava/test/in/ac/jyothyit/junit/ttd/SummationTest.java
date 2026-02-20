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
public class SummationTest {
    
    public SummationTest() {
    }

    @Test
    public void testSomeMethod() {
        assertEquals(6,Summation.sum(3));
                assertEquals(10,Summation.sum(4));
                        assertEquals(15,Summation.sum(5));


    }
    
}
