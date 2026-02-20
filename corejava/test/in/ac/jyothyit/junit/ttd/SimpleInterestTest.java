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
public class SimpleInterestTest {
    
    public SimpleInterestTest() {
    }

    @Test
    public void testFindSimpleInterest() {
        assertEquals(200,SimpleInterest.findSimpleInterest(1000, 2, 10),1);
                assertEquals(2400,SimpleInterest.findSimpleInterest(10000, 3, 8),1);

    }
    
}
