package com.sudoku.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuickTest {
    
    @Test
    public void testJUnitWorks() {
        assertTrue(true);
        System.out.println("✅ JUnit 5 está funcionando!");
    }
    
    @Test
    public void testSimpleMath() {
        assertEquals(4, 2 + 2);
        assertNotEquals(5, 2 + 2);
    }
}