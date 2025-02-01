package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import model.Assignment;

public class TestAssignment {
    
    Assignment as;

    @BeforeEach
    void runBefore() {
        as = new Assignment("Phase 1", "Console based application", "January 28, 2025", "high", "cpsc");
    }

    @Test
    void testGetters() {
        assertEquals("Phase 1", as.getName());
        assertEquals("Console based application", as.getNote());
        assertEquals("January 28, 2025", as.getDate());
        assertEquals("high", as.getPriority());
        assertEquals("cpsc", as.getCategory());
        assertEquals(0, as.getGrade());
    }

    @Test
    void testSetters() {
        as.changeName("Phase 2");
        assertEquals("Phase 2", as.getName());
        as.changeNote("GUI application");
        assertEquals("GUI application", as.getNote());
        as.changeDate("January 31, 2025");
        assertEquals("January 31, 2025", as.getDate());
        as.changePriority("low");
        assertEquals("low", as.getPriority());
        as.changeCategory("math");
        assertEquals("math", as.getCategory());
        as.changeGrade(91);
        assertEquals(91, as.getGrade());
    }
}
