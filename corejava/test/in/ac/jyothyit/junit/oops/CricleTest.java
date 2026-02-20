/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package in.ac.jyothyit.junit.oops;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Admin
 */
public class CricleTest {
    Cricle c1;
    Cricle c2;
    public CricleTest() {
        c1 = new Cricle(10);
        c2 = new Cricle(20);
    }

    @Test
    public void testFindPerimeter() {
        assertEquals(62.83,c1.findPerimeter(),2);
                assertEquals(125.66,c2.findPerimeter(),2);
    }
    @Test
    public void testFindArea() {
        assertEquals(314.6,c1.findArea(),2);
                assertEquals(1256.6,c2.findArea(),2);

    }
    
}
