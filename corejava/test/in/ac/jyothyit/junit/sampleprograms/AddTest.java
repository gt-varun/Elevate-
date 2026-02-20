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
public class AddTest {
    
    public AddTest() {
    }

    @Test
    public void testAdd() {
        assertEquals(4,Add.add(2, 2));
         assertEquals(8,Add.add(5, 3));
    }
    
}
