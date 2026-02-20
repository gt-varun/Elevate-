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
public class TriangleTest {
    Triangle t1;
    Triangle t2;
    
    public TriangleTest() {
        t1= new Triangle(3,4,5);
        t2= new Triangle(4,5,6);
    }

    @Test
    public void testFindPerimeter() {
        assertEquals(12,t1.findPerimeter());
        assertEquals(15,t2.findPerimeter());
    }

    @Test
    public void testFindArea() {
        assertEquals(6.0,t1.findArea(),1);
        assertEquals(9.92,t2.findArea(),2);
        
    }
    
}
