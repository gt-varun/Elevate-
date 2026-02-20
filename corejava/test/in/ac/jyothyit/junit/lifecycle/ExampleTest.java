/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package in.ac.jyothyit.junit.lifecycle;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.Ignore;

/**
 *
 * @author Admin
 */
public class ExampleTest {
    
    public ExampleTest() {
    }
    
    @Before
    public void setUp() {
        System.out.println("setup");
    }
    
    @After
    public void tearDown() {
        System.out.println("teardwon");
    }

    @Test
    public void testAlpha() {
    }

    @Ignore
    public void testBeta() {
        fail();
    }

    @Test
    public void testGama() {
    }
    
}
