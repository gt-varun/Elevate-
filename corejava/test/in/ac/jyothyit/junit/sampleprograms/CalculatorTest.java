/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package in.ac.jyothyit.junit.sampleprograms;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Admin
 */
public class CalculatorTest {
    
    public CalculatorTest() {
    }

    @Test
    public void testAdd() {
       assertEquals(4,Calculator.add(2, 2));
    }

    @Test
    public void testSub() {
               assertEquals(0,Calculator.sub(2, 2));
    }

    @Test
    public void testMul() {
               assertEquals(190,Calculator.mul(19, 10));
    }

    @Test
    public void testDiv() {
               assertEquals(1,Calculator.div(2, 2));
    }

    @Test
    public void testModulo() {
               assertEquals(0,Calculator.modulo(2, 2));
    }
    
}
